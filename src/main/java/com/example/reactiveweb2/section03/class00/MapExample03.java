package com.example.reactiveweb2.section03.class00;

import com.example.reactiveweb2.common.SampleData;
import com.example.reactiveweb2.utils.Logger;
import reactor.core.publisher.Flux;

/**
 * map 활용 예제
 *  - Morse Code를 알파벳으로 변환하는 예제
 */
public class MapExample03 {
    public static void main(String[] args) {
        Flux
            .just("...", "---", "...")
            .map(code -> transformMorseCode(code))
            .subscribe(Logger::onNext);
    }

    public static String transformMorseCode(String morseCode) {
        return SampleData.morseCodeMap.get(morseCode);
    }
}
