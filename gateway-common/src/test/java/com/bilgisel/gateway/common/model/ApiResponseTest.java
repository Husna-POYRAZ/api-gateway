package com.bilgisel.gateway.common.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ApiResponseTest {

    @Test
    void ok_shouldReturnSuccessResponse() {
        ApiResponse<String> response = ApiResponse.ok("data");
        assertThat(response.isSuccess()).isTrue();
        assertThat(response.getData()).isEqualTo("data");
    }

    @Test
    void error_shouldReturnFailureResponse() {
        ApiResponse<Void> response = ApiResponse.error("Something went wrong");
        assertThat(response.isSuccess()).isFalse();
        assertThat(response.getMessage()).isEqualTo("Something went wrong");
    }
}
