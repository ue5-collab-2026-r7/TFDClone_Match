# TFDClone_Match

TFD 모작의 **매치메이킹 서버** (Spring Boot).
게임 속 화면은 언리얼 데디케이티드 서버, 화면 밖의 일(닉네임#태그, 파티, 초대, 모집글, 매칭, 보스전 방 배정)은 이 서버가 담당한다.

```
UE Client ──REST/WS──▶ Match Server(Spring) ◀──REST── UE Dedicated (허브 / 보스전)
                          │            │
                        MySQL        Redis
                   (유저·파티·모집·   (매칭 큐·입장권·
                     매치 기록)        서버 heartbeat)
```

## 패키지 구조

```
com.tfdclone.tfdclone_match
├── global/                 # 도메인 공통
│   ├── config/             # WebSocket, Redis, JPA, Web 설정 / @ConfigurationProperties
│   ├── auth/               # 유저 인증, 데디 서버 X-Server-Key 인증 필터
│   ├── exception/          # ErrorCode, BusinessException, GlobalExceptionHandler
│   └── response/           # 공통 응답 포맷
├── domain/
│   ├── user/               # /api/users/**    내 정보, 닉네임 등록(태그 발급), 유저 검색
│   ├── party/              # /api/parties/**  내 파티, 탈퇴, 초대 보내기/수락/거절
│   ├── recruit/            # /api/recruits/** 모집글 등록/목록/취소, 참가 신청/수락/거절
│   ├── match/              # /api/matches/**  보스전 입장 요청, 매칭 취소, 결과 보고
│   └── server/             # /api/servers/**  데디 서버 heartbeat, 입장권 verify (서버 전용)
│       각 도메인: controller / service / repository / entity / dto
└── notification/           # /ws/notifications  초대·참가신청·파티변경·매칭완료 알림
    ├── handler/
    ├── service/
    └── dto/
```

## 설정 파일

| 파일 | 용도 |
|---|---|
| `application.yml` | 공통 + 매치메이킹 커스텀 값(`match.*`) |
| `application-local.yml` | 로컬 개발 (docker-compose의 MySQL/Redis, ddl-auto=update) |
| `application-prod.yml` | 배포. 민감 값은 전부 환경변수 |
| `src/test/resources/application-test.yml` | 테스트 (H2 인메모리) |
| `.env.example` | 환경변수 템플릿 → `.env`로 복사 (커밋 금지) |

## 로컬 실행

```bash
cp .env.example .env
docker compose up -d        # MySQL + Redis
./gradlew bootRun           # 기본 프로필 local
```

> 설정 파일(`application*.yml`)은 git에 올라가지 않는다. 처음 받았다면 `src/main/resources`의 `*.yml.example`을 복사해 `.example`을 뗀 이름으로 만든 뒤 DB 정보를 채운다.
