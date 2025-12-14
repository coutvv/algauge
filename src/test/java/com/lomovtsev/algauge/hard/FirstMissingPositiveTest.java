package com.lomovtsev.algauge.hard;

import com.lomovtsev.alguage.leet.hard.FirstMissingPositive;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FirstMissingPositiveTest {
    
    FirstMissingPositive firstMissingPositive = new FirstMissingPositive();

    @Test
    void testKek() {
        int res = firstMissingPositive.firstMissingPositive(
                new int[]{7, 5, 6, 2, 1, 3, -2, -1, -7, 0}
        );

        Assertions.assertEquals(4, res);
    }

    @Test
    public void testInfinity() {
        int res = firstMissingPositive.firstMissingPositive(new int[]{2, 2, 2});

        Assertions.assertEquals(1, res);
    }

    @Test
    public void firstMissingPositiveTest() {
        int res = firstMissingPositive.firstMissingPositive(new int[]{1, 3, 5, 6, 4});

        Assertions.assertEquals(2, res);
    }

    @Test
    public void firstMissingPositiveTest2() {
        int res = firstMissingPositive.firstMissingPositive(new int[]{3, 4, 5, 6});

        Assertions.assertEquals(1, res);
    }


    @Test
    public void firstMissingPositiveTest3() {
        int res = firstMissingPositive.firstMissingPositive(new int[]{-2, -1, 0, 1});

        Assertions.assertEquals(2, res);
    }
}
