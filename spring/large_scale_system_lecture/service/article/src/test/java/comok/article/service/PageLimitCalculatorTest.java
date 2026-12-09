package comok.article.service;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class PageLimitCalculatorTest {
    @Test
    void testPageLimitCalculator() {
        calculatePageLimit(1L, 30L, 10L, 301L);
        calculatePageLimit(7L, 30L, 10L, 301L);
        calculatePageLimit(10L, 30L, 10L, 301L);
        calculatePageLimit(11L, 30L, 10L, 601L);
        calculatePageLimit(12L, 30L, 10L, 601L);
    }

    void calculatePageLimit(Long page, Long pageSize, Long moveablePageCount, Long expcted) {
        Long result = PageLimitCalculator.calculatePageLimit(page, pageSize, moveablePageCount);
        assertThat(result).isEqualTo(expcted);
    }
}
