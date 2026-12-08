package com.tfdclone.tfdclone_match.domain.user.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

/*
닉네임 뒤에 붙는 #태그를 만드는 부품.
*/
@Component
public class TagGenerator {

    private final int length;
    private final int bound;
    private final String format;

    public TagGenerator(@Value("${match.user.tag-length:4}") int length) {
        if (length < 1 || length > 9) {
            throw new IllegalArgumentException("tag-length 는 1~9 사이여야 합니다: " + length);
        }
        this.length = length;
        this.bound = (int) Math.pow(10, length);
        this.format = "%0" + length + "d";
    }

    /** 0000 ~ 9999 중 하나를 앞자리 0을 유지한 문자열로 반환 (예: 7 -> "0007") */
    public String generate() {
        int number = ThreadLocalRandom.current().nextInt(bound); // 0 이상 bound 미만
        return String.format(format, number);
    }

    /** 한 닉네임이 가질 수 있는 최대 태그 수. 서비스에서 재시도 상한 정할 때 참고용 */
    public int capacity() {
        return bound;
    }

    public int length() {
        return length;
    }
}
