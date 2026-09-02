package io.github.thiagojosetj.studyflow.shared.pagination;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PageRequestPolicyTest {

    private PageRequestPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new PageRequestPolicy();
    }

    @Test
    void shouldUseDefaultsWhenParametersAreAbsent() {
        PageParameters result = policy.resolve(null, null);

        assertThat(result).isEqualTo(new PageParameters(0, 20));
    }

    @Test
    void shouldKeepValidParameters() {
        PageParameters result = policy.resolve(3, 100);

        assertThat(result).isEqualTo(new PageParameters(3, 100));
    }

    @Test
    void shouldRejectNegativePage() {
        assertThatThrownBy(() -> policy.resolve(-1, 20))
                .isInstanceOf(InvalidPageRequestException.class)
                .hasMessage("Page must be greater than or equal to zero.")
                .extracting("field")
                .isEqualTo("page");
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 101})
    void shouldRejectSizeOutsideAllowedRange(int size) {
        assertThatThrownBy(() -> policy.resolve(0, size))
                .isInstanceOf(InvalidPageRequestException.class)
                .hasMessage("Size must be between 1 and 100.")
                .extracting("field")
                .isEqualTo("size");
    }
}

