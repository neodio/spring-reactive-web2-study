package com.example.reactiveweb2.section02.class01;

import com.example.reactiveweb2.utils.Logger;
import com.example.reactiveweb2.utils.TimeUtils;
import java.time.Duration;
import reactor.core.publisher.Flux;

/**
 * skip 기본 개념 예제
 *  - 파라미터로 입력한 숫자만큼 Upstream에서 emit 되는 데이터를 건너뛴 후, 건너뛴 다음(next) 데이터부터 Downstream으로 emit 한다.
 */
public class SkipExample01 {
    public static void main(String[] args) {
        Flux
            .interval(Duration.ofSeconds(1))
            .doOnNext(Logger::doOnNext)
            .skip(3)
            .subscribe(Logger::onNext);

        TimeUtils.sleep(5000L);
    }
}
