package com.example.reactiveweb2.section03.class02;

import com.example.reactiveweb2.common.SampleData;
import com.example.reactiveweb2.utils.Logger;
import java.util.List;
import reactor.core.publisher.Flux;
import reactor.util.function.Tuple2;

/**
 * flatMapIterable 기본 개념 예제
 *  - Iterable로 emit 된 데이터를 순차적으로 평탄화 한다.
 *  - 유형별 코로나 백신 list 를 평탄화 하는 예제
 */
public class FlatMapIterableExample {
    public static void main(String[] args) {
        Flux.just(getViralVectorVaccines(), getmRNAVaccines(), getSubunitVaccines())
                .flatMapIterable(vaccines -> vaccines)
                .subscribe(Logger::onNext);
    }

    private static List<Tuple2<SampleData.CoronaVaccine, Integer>> getViralVectorVaccines() {
        return SampleData.viralVectorVaccines;
    }

    private static List<Tuple2<SampleData.CoronaVaccine, Integer>> getmRNAVaccines() {
        return SampleData.mRNAVaccines;
    }

    private static List<Tuple2<SampleData.CoronaVaccine, Integer>> getSubunitVaccines() {
        return SampleData.subunitVaccines;
    }
}
