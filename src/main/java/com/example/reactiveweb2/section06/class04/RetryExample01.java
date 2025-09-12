package com.example.reactiveweb2.section06.class04;

import com.example.reactiveweb2.utils.Logger;
import com.example.reactiveweb2.utils.TimeUtils;
import java.time.Duration;
import reactor.core.publisher.Flux;

/**
 * retry 기본 개념 예제
 *  - 에러가 발생했을 때, 지정된 횟수만큼 원본 Publisher의 Sequence를 다시 구독한다.
 */
public class RetryExample01 {
    public static void main(String[] args) throws InterruptedException {
        final int[] count = {1};
        Flux
            .range(1, 3)
            .delayElements(Duration.ofSeconds(1))
            .map(num -> {
                if (num == 3 && count[0] == 1) {
                    count[0]++;
                    TimeUtils.sleep(1000);
                }

                return num;
            })
            .timeout(Duration.ofMillis(1500))
            .retry(1)
            .subscribe(Logger::onNext,
                    Logger::onError,
                    Logger::onComplete);

        TimeUtils.sleep(7000);
    }
}