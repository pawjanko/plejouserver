package com.ligazo.ligazoserver.controller.auth;

import com.ligazo.ligazoserver.transport.auth.CreateUserDto;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.BLANK_VALUE;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.GOOD_EMAIL;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.GOOD_FIRST_LAST_NAME;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.GOOD_PASSWORD;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.TOO_LONG_FIRST_LAST_NAME;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.TOO_LONG_PASSWORD;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.TOO_SHORT_FIRST_LAST_NAME;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.TOO_SHORT_PASSWORD;
import static com.ligazo.ligazoserver.controller.auth.AuthControllerValidationTest.WRONG_EMAIL;
import static com.ligazo.ligazoserver.testutil.SerializationUtil.asJsonString;
import static org.hamcrest.core.StringContains.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerValidationTest {
    private static final MediaType APPLICATION_JSON_UTF8 = new MediaType(MediaType.APPLICATION_JSON.getType(), MediaType.APPLICATION_JSON.getSubtype(), StandardCharsets.UTF_8);
    public static final String VALIDATION_FAILED_RESPONSE = "{\"messageCode\":\"validation-failed\"}";
    public static final String USERS_ENDPOINT = "/v1/users";
    public static final String GOOD_FIRST_LAST_NAME = "Piotr Nowak";
    public static final String BLANK_VALUE = "";
    public static final String TOO_LONG_FIRST_LAST_NAME = StringUtils.repeat("A", 31);
    public static final String TOO_SHORT_FIRST_LAST_NAME = StringUtils.repeat("A", 2);
    public static final String GOOD_PASSWORD = "dkj7$@ku";
    public static final String TOO_SHORT_PASSWORD = StringUtils.repeat("A", 7);
    public static final String TOO_LONG_PASSWORD = StringUtils.repeat("A", 31);
    public static final String WRONG_EMAIL = "pawel@foo.com.";
    public static final String GOOD_EMAIL = "pawel@foo.com";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldValidationFailWhenEmptyRequest() throws Exception {
        mockMvc.perform(post(USERS_ENDPOINT).contentType(APPLICATION_JSON_UTF8)
                .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString(VALIDATION_FAILED_RESPONSE)));

    }

    @Test
    void shouldValidationNotFail() throws Exception {
        mockMvc.perform(post(USERS_ENDPOINT).contentType(APPLICATION_JSON_UTF8)
                .content(asJsonString(new CreateUserDto(GOOD_FIRST_LAST_NAME, GOOD_EMAIL, GOOD_PASSWORD))))
                .andExpect(status().isInternalServerError()); // Cause Keycloak is down
    }

    @ParameterizedTest
    @ArgumentsSource(RegistrationWrongArgumentsProvider.class)
    void shouldValidationFail(String firstLastName, String email, String password) throws Exception {
        mockMvc.perform(post(USERS_ENDPOINT).contentType(APPLICATION_JSON_UTF8)
                .content(asJsonString(new CreateUserDto(firstLastName, email, password))))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString(VALIDATION_FAILED_RESPONSE)));
    }
}

class RegistrationWrongArgumentsProvider implements ArgumentsProvider {

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return Stream.of(
                Arguments.of(GOOD_FIRST_LAST_NAME, WRONG_EMAIL, GOOD_PASSWORD),
                Arguments.of(TOO_LONG_FIRST_LAST_NAME, GOOD_EMAIL, GOOD_PASSWORD),
                Arguments.of(TOO_SHORT_FIRST_LAST_NAME, GOOD_EMAIL, GOOD_PASSWORD),
                Arguments.of(BLANK_VALUE, GOOD_EMAIL, GOOD_PASSWORD),
                Arguments.of(GOOD_FIRST_LAST_NAME, BLANK_VALUE, GOOD_PASSWORD),
                Arguments.of(GOOD_FIRST_LAST_NAME, GOOD_EMAIL, BLANK_VALUE),
                Arguments.of(GOOD_FIRST_LAST_NAME, GOOD_EMAIL, TOO_SHORT_PASSWORD),
                Arguments.of(GOOD_FIRST_LAST_NAME, GOOD_EMAIL, TOO_LONG_PASSWORD)
        );
    }
}
