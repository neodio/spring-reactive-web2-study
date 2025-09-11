package com.example.reactiveweb2.section03.class03;

import com.example.reactiveweb2.common.SampleData;
import com.example.reactiveweb2.utils.Logger;
import java.util.List;
import reactor.core.publisher.Flux;
import reactor.util.function.Tuple2;

/**
 * Concat 활용 예제
 *  - 유형별 코로나 백신 list 를 concat 하는 예제
 */
public class ConcatExample03 {
    public static void main(String[] args) {
        Flux
            .concat(
                Flux.fromIterable(getViralVectorVaccines()),
                Flux.fromIterable(getmRNAVaccines()),
                Flux.fromIterable(getSubunitVaccines()))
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
