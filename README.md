## 2주차: 스프링 부트 개발환경 설정 및 테스트

### 1. 주요 학습 내용
- 웹 트렌드 및 프레임워크
  - Spring Boot (2014년 등장): 기존 Spring Framework의 복잡한 XML 설정 부담을 줄이고, 자동 환경 설정(Auto Configuration)·자동 빌드 및 리로드(LiveReload)·내장 서버를 통해 개발 편의성을 높인 JVM 기반 프레임워크
  - 전자정부 표준 프레임워크 (eGovFrame): Spring 기반의 국내 공공기관 웹 개발 표준 프레임워크(4.3.x / 5.x)로, 표준화된 아키텍처와 재사용성을 제공하며 최근 스프링 부트 지원이 추가됨
- 스프링 부트 동작 과정 및 MVC 패턴
  - 내장 WAS & Spring 컨테이너: 별도 서버 설치 없이 내장 Apache Tomcat으로 동적 웹 페이지를 실행하며, Spring 컨테이너가 객체 생명주기 및 의존성 주입(DI)을 관리
  - MVC 디자인 패턴: Model(페이지에 전달할 데이터 저장), View(Thymeleaf 템플릿 엔진 기반 사용자 화면 구성), Controller(요청 URL 매핑 및 전체 흐름 제어)
  - DispatcherServlet(Front Controller) 요청 처리 흐름
    1. 클라이언트 요청(`/URI`) 수신 (`DispatcherServlet`)
    2. `HandlerMapping`을 통해 요청 경로와 매핑된 `Controller` 탐색
    3. `Controller`에서 비즈니스 로직 처리 후 `Model`에 데이터 저장 및 `viewName` 반환
    4. `ViewResolver`가 `resources/templates/` 하위의 `viewName.html` 탐색
    5. `Thymeleaf`가 서버 측에서 HTML로 렌더링하여 클라이언트에 최종 응답
- 주요 어노테이션 및 Thymeleaf 기초
  - 어노테이션: `@SpringBootApplication`(부트 앱 설정), `@Controller`(View 반환 컨트롤러), `@RestController`(REST API 컨트롤러), `@RequestMapping`, `@GetMapping`, `@PostMapping` 등
  - Thymeleaf 문법: `<html xmlns:th="http://www.thymeleaf.org">` 선언 후 `th:text="${data}"` 변수 표현식으로 서버 데이터 출력

### 2. 실습 및 활동 내용
- 개발 환경 설정 (VS Code & JDK)
  - VS Code 설치 및 UI 구성(탐색기, 소스 제어, 실행/디버그, 확장) 확인
  - Java 25 LTS (JDK 25.0.2) 설치 및 VS Code 확장 팩(`Extension Pack for Java`, `Spring Boot Extension Pack`) 설치
  - JDK 인식 오류 방지를 위해 `settings.json`에 `java.jdt.ls.java.home` 및 `spring-boot.ls.java.home` 경로 설정
- 스프링 부트 프로젝트 생성 (Maven)
  - `Spring Initializr: Create a Maven Project`로 새 프로젝트 생성 (Spring Boot 4.x, Group Id: `com.example`, Packaging: `Jar`, Java 25, 영문 경로 지정)
  - 7가지 핵심 의존성 추가: `Spring Boot DevTools`, `Lombok`, `Spring Web`, `Spring Web Services`, `Thymeleaf`, `Spring Data JPA`, `MySQL Driver`
  - 프로젝트 디렉터리 구조(`src/main/java`, `src/main/resources/templates`, `static`, `pom.xml`) 확인
- 기본 화면 실행 및 의존성 오류 해결
  - `src/main/resources/templates/index.html` 작성 후 `DemoApplication.java` 실행(`Ctrl + F5`)
  - DB 미연동 환경에서 발생하는 실행 오류 해결을 위해 `pom.xml`의 `spring-boot-starter-data-jpa` 및 MySQL Driver 의존성 주석 처리 후 `http://localhost:8080/` 접속 테스트 완료
- URL 매핑 및 컨트롤러·뷰 연동
  - 정적 파일(`/hello.html`) 직접 호출 시 발생하는 `404 Not Found` 에러 확인 및 컨트롤러 매핑 방식으로 해결
  - `DemoController.java` 생성: `@Controller` 및 `@GetMapping("/hello")` 메서드를 구현해 `Model`에 `"data"` 속성(`"반갑습니다."`)을 담아 `"hello"` 뷰 반환
  - `index.html`에서 `/hello` 링크 이동 및 `hello.html`에서 `th:text="${data}"` 동적 텍스트 출력·메인(`/`) 복귀 동작 확인
- Git / GitHub 연동
  - VS Code 소스 제어(Source Control)를 통해 변경 파일 스테이징(`+`), Commit 및 GitHub 원격 저장소 Push 진행

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

## 3주차: 포트폴리오 작성하기 (프론트엔드)

### 1. 학습 내용
- 웹 호스팅 및 서버 환경 이해
  - 일반 웹 호스팅: 카페24, 아임웹, 가비아 등 저렴한 비용으로 서버 일부 공간을 임대하는 방식
  - 맞춤형 서버: 고정 자원을 쓰는 VPS 호스팅과 트래픽에 따라 자원을 유연하게 확장·축소하는 클라우드 방식 비교
- Spring Boot 3.5 (Java 21) 기술 스택
  - 서버 및 빌드: Apache Tomcat(WAS), Maven, JUnit 5
  - 응답 처리 방식: Thymeleaf 템플릿 엔진 기반 MVC 방식 및 데이터 중심 API 방식
  - 데이터베이스: MySQL 및 MySQL Driver 연동 구조 이해
- Bootstrap v5 프레임워크 및 웹 개발 로드맵
  - 모바일 우선(Mobile-first) 반응형 그리드 시스템, 유틸리티 클래스, 컴포넌트 구조 학습
  - roadmap.sh 로드맵을 참고해 보유 기술(HTML, CSS, JS, Java)과 확장 기술(REST, OAuth, HTTPS, WebSocket 등) 점검

### 2. 실습 및 활동 내용
- Bootstrap 5 포트폴리오 템플릿 구축
  - First Portfolio (TemplateMo 578) 템플릿을 다운로드해 Spring Boot 구조에 맞게 배치 (`index.html`은 `templates/`, 정적 리소스는 `static/`)
  - `index.html` 상단에 Thymeleaf 네임스페이스를 선언하고, 정적 리소스 경로를 `th:href="@{/...}"`, `th:src="@{/...}"` 표현식으로 일괄 변환
  - 브라우저 개발자 도구(F12)로 `<head>` 리소스 연동 상태와 `<label for>` 및 입력 필드 `id` 매칭 여부(웹 접근성·자동완성) 점검
- 프로필 및 네비게이션 커스터마이징
  - 상단 고정 네비게이션 바(`#section_1`~`#section_5`) 앵커 스크롤 동작 확인, 메뉴 한글화 및 CSS 변수(`--menu-font-size` 등) 수정
  - 자기소개 핵심 키워드(관심 분야·강점·목표)를 정리해 Hero 섹션 문구 수정 및 프로필 이미지(`static/images/profile.png`) 적용
  - 기술(Services) 영역을 4가지 핵심 분야(웹, AI, 보안, 게임 등)로 개편하고 Bootstrap Icons 및 최신 CDN을 연동해 아이콘 교체
- 기술 상세 페이지(`detailed_web.html`) 연동 및 보안 속성 적용
  - 별도 컨트롤러(`@GetMapping`) 매핑 없이 정적 페이지로 접근하도록 `src/main/resources/public/` 경로에 `detailed_web.html` 배치
  - 상세 페이지 링크에 `target="_blank" rel="noopener noreferrer"` 속성을 적용해 탭 내핑(Tabnabbing) 피싱 방지 및 유입 경로 노출 차단
- 반응형 테스트 및 GitHub 업로드
  - 개발자 도구 기기 툴바(`Ctrl + Shift + M`)로 모바일·태블릿 해상도별 반응형 UI 출력 검증
  - 실습 내용을 `README.md`에 정리한 뒤 Commit & Push하여 GitHub 원격 저장소에 반영

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

## 4주차: 데이터베이스 연동 및 테스트

- 웹 및 데이터베이스 트렌드 분석
  - DBMS 동향: RDBMS(PostgreSQL, MySQL, Oracle, MariaDB 등)가 여전히 주류를 이루며, AI 및 빅데이터 확산에 따라 NoSQL(MongoDB, Redis 등)과 클라우드 환경 활용도 증가
  - MySQL 특징: 오픈소스 기반 RDBMS로 8.x~9 버전부터 JSON 컬렉션 등 NoSQL 기능을 함께 지원
  - Spring Data JPA (ORM): SQL을 직접 작성하는 대신 자바 객체(Entity)와 DB 테이블을 매핑하여 메서드 호출만으로 데이터 영속성 및 트랜잭션 제어

- 개발 환경 구축 및 MySQL 연동
  - 의존성 설정 (pom.xml): spring-boot-starter-data-jpa 모듈 활성화 및 com.mysql:mysql-connector-j 드라이버 추가
  - MySQL 서버 및 DB 구성: MySQL 8.0 Server 설치, 계정(root, spring) 설정 및 spring 데이터베이스 생성
  - 애플리케이션 설정 (application.properties): DB 접속 URL, 계정 정보, 드라이버 등록 및 hibernate.ddl-auto=update, show-sql=true 설정 후 HikariPool 연결 확인
  - 개발 도구 확장: VS Code의 MySQL 확장 모듈(Database Client)을 연동하여 GUI 환경에서 테이블 구조 및 SQL 쿼리 관리

- 계층형 아키텍처(MVC) 패키지 구조 개편
  - controller: 클라이언트 HTTP 요청 매핑 및 응답 반환 (DemoController.java)
  - model.domain: DB 테이블과 매핑되는 엔티티 클래스 관리
  - model.service: 비즈니스 로직 처리 및 트랜잭션 관리
  - model.repository: JPA 기반 DB 접근 및 쿼리 실행 계층
  - resources/templates: Thymeleaf 기반 View 화면 템플릿

- Spring Data JPA 기반 테스트 페이지 구현 및 검증
  - Entity (TestDB.java): @Entity, @Table(name = "testdb"), @Id, @GeneratedValue, Lombok @Data를 이용해 테이블 스키마 정의 및 자동 테이블 생성 확인
  - Repository (TestRepository.java): JpaRepository<TestDB, Long> 상속 및 findByName(), findAll() 등 조회 메서드 구성
  - Service (TestService.java): @Service 등록 및 @Autowired 의존성 주입을 통한 데이터 조회 로직 구현
  - Controller (DemoController.java): @GetMapping("/testdb") 경로 매핑 후 조회 데이터를 Model에 담아 뷰로 전달
  - View (testdb.html) 및 데이터 테스트: VS Code MySQL 확장에서 testdb 테이블에 테스트 데이터 INSERT 후 Thymeleaf(th:text, th:each)로 브라우저(localhost:8080/testdb) 출력 검증

- 버전 관리 (Git / GitHub)
  - 4주차 데이터베이스 연동 및 테스트 코드 작업 내역을 README.md에 정리 후 Git Commit 및 Push 수행

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

# 5주차: 로그인·로그아웃 및 비밀번호 암호화

- 강의: 자바웹프로그래밍(2)
- 핵심 기술: Spring Boot, Spring Security, Spring Data JPA, MySQL, Thymeleaf

## 주요 학습 내용

- 웹 보안과 인증·인가
  - OWASP Top 10 (2025): A01 접근 제어 실패(비로그인 사용자의 URL 직접 접근 차단), A07 인증 실패(취약한 로그인 로직 방어)
  - 인증(Authentication): 신원 확인 단계 (아이디·비밀번호 로그인)
  - 인가(Authorization): 권한 검증 단계 (USER / ADMIN 권한 확인, 인증 통과 후 수행)

- 비밀번호 암호화 (단방향 해시)
  - 복호화가 불가능한 단방향 해시(Hash) 방식으로 비밀번호 저장
  - BCrypt: 비밀번호 저장 전용, 22자 무작위 Salt 자동 생성, 의도적으로 느린 연산으로 무차별 대입 공격 방어, 60자 문자열 출력 및 matches()로만 검증
  - SHA-256: 파일 무결성 검증·디지털 서명 용도, 기본 Salt 미포함, 빠른 연산 속도, 64자 16진수 출력

- 로그인 인증 방식과 Spring Security
  - 세션(Session) 기반 인증: 서버가 로그인 상태를 저장하고 브라우저는 JSESSIONID 쿠키로 식별하는 전통적 웹(Thymeleaf, JSP) 방식
  - Spring Security 필터 체인(SecurityFilterChain): 요청이 컨트롤러에 도달하기 전 CsrfFilter, UsernamePasswordAuthenticationFilter, LogoutFilter, AuthorizationFilter를 순차 통과하며 보안 검사 수행

## 실습 및 구현 활동

- 프로젝트 환경 설정
  - 4주차 MySQL DB 연동(testdb) 및 MVC 폴더 구조 점검
  - pom.xml에 spring-boot-starter-security, thymeleaf-extras-springsecurity6 의존성 추가
  - 제공된 프론트엔드 템플릿(login.html, signup.html, index.html) 확인

- 계층별 백엔드 구현
  - config/SecurityConfig.java: @Configuration 및 @EnableWebSecurity 설정, BCryptPasswordEncoder 빈 등록, URL 접근 제어(메인·로그인·회원가입·정적 리소스는 permitAll, 나머지는 authenticated), 커스텀 로그인(/login) 및 로그아웃(POST /logout 시 세션 무효화 및 JSESSIONID 삭제) 구성
  - model/domain/Member.java: member 테이블 매핑 엔티티 (id, unique 제약조건이 적용된 username, 암호화된 password, name, role)
  - model/repository/MemberRepository.java: JpaRepository 상속 및 findByUsername(), existsByUsername() 쿼리 메서드 정의
  - model/dto/MemberForm.java: 회원가입 폼 바인딩용 DTO (엔티티 직접 노출을 막아 클라이언트 측 role 권한 조작 방지)
  - model/service/MemberService.java: 아이디 중복 검증 및 비밀번호 암호화(encode) 후 USER 권한으로 가입 처리, UserDetailsService 구현(loadUserByUsername)으로 스프링 시큐리티 로그인 연동
  - controller/MemberController.java: GET /login, GET /signup 화면 라우팅 및 POST /signup 가입 처리와 중복 아이디 예외 핸들링

- 뷰 연동, 테스트 및 보안 관리
  - Thymeleaf Security 연동: sec:authorize, sec:authentication 속성으로 로그인 전후 네비게이션 UI 분기 처리 및 th:action의 CSRF 토큰 자동 삽입 확인
  - 통합 흐름 검증: 회원가입(DB 내 BCrypt 해시 저장 확인) -> 로그인(JSESSIONID 발급 및 보호 페이지 접근) -> 로그아웃(세션·쿠키 삭제 및 재접근 차단) 테스트
  - 민감 정보 분리: DB 접속 정보를 application-secret.properties로 분리하고 .gitignore에 등록하여 계정 정보 노출 방지

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

# 6주차: 권한(ROLE) 기반 접근 제어 및 관리자 페이지 분리

## 주요 학습 내용

- 웹 보안 트렌드 및 접근 제어
  - OWASP Top 10 (A01 접근 제어 실패): 화면에서 메뉴만 숨기는 것은 보안이 아니며, URL 직접 입력(`/admin`), 파라미터 변조(IDOR), 권한 상승(`USER` -> `ADMIN`)을 막기 위해 요청마다 서버 측 인가(Authorization) 검증이 필수적임
  - 인증(Authentication)과 인가(Authorization): 로그인으로 신원을 확인하는 인증 이후, 해당 리소스에 접근할 권한(`ROLE`)이 있는지 검증하는 인가 절차를 수행함
  - 권한 관리 모델 및 원칙: 역할 단위로 권한을 부여하는 RBAC(Role-Based Access Control) 모델과 꼭 필요한 권한만 부여해 계정 탈취 피해를 줄이는 최소 권한 원칙(Least Privilege)을 적용함

- Spring Security 권한(ROLE) 및 세션 동작 원리
  - `ROLE_` 접두사 자동 처리: `UserDetailsService`에서 `.roles("ADMIN")`으로 설정하면 내부적으로 `ROLE_ADMIN` 권한으로 변환되므로, `hasRole("ADMIN")`에는 `ROLE_`을 제외한 역할명만 전달함
  - DB 권한과 세션 권한의 차이: 권한 정보는 로그인 시점의 DB 값이 세션에 복사되므로, DB에서 `role`을 직접 수정한 경우 로그아웃 후 재로그인해야 변경된 권한이 반영됨

- 3단계 접근 제어 (이중 잠금 구조)
  - 화면(View) 제어: Thymeleaf의 `sec:authorize` 속성으로 권한에 따라 메뉴와 버튼 노출을 제어함 (UI 편의 목적)
  - URL 기반 1차 잠금: `SecurityConfig`의 `requestMatchers`를 통해 컨트롤러 진입 전 URL 패턴(`/admin/**`) 단위로 차단하며, 구체적인 경로 규칙은 `anyRequest()`보다 상단에 배치함
  - 메서드 기반 2차 잠금: `@EnableMethodSecurity` 활성화 후 서비스 메서드에 `@PreAuthorize`를 적용해 실행 직전 권한을 재검증함

## 실습 및 구현 활동

- 프로젝트 및 화면 구조 확장
  - 관리자용 회원 관리 화면(`templates/admin/members.html`)과 403 접근 거부 커스텀 에러 페이지(`templates/error/403.html`)를 추가하고, `index.html` 및 `mypage.html`을 구성함

- 내 정보 페이지(`/mypage`) 구현
  - URL 파라미터(`?id=3`) 대신 Spring Security의 `Principal` 객체(`principal.getName()`)로 현재 로그인한 사용자 정보를 조회해 타인 정보 열람(IDOR)을 차단하고 DB 권한과 세션 권한을 비교함

- 관리자 계정 생성 및 회원 관리 기능 구현
  - 일반 회원가입(BCrypt 암호화 적용) 후 MySQL에서 `UPDATE member SET role = 'ADMIN'` 쿼리로 관리자 계정을 설정함
  - `AdminController`(`@RequestMapping("/admin")`)를 분리해 전체 회원 목록 조회(`GET /admin/members`), 권한 변경(`POST /admin/members/{id}/role`), 회원 삭제(`POST /admin/members/{id}/delete`) 기능을 구현함
  - `MemberService`에서 허용 권한 화이트리스트(`USER`, `ADMIN`) 검증으로 비정상 요청을 차단하고, `RedirectAttributes`와 `redirect:`(PRG 패턴)를 적용해 새로고침 시 중복 전송을 방지함

- 보안 규칙 적용 및 테스트
  - `SecurityConfig`에 `.requestMatchers("/admin/**").hasRole("ADMIN")`을 추가하고, `MemberService`의 `changeRole()`, `deleteMember()`에 `@PreAuthorize("hasRole('ADMIN')")`을 적용함
  - 상태별 접근 검증: 비로그인 접근 시 로그인 페이지 리다이렉트(`302`), 일반 회원(`USER`) 접근 및 권한 변경 시도 시 접근 거부(`403`), 관리자(`ADMIN`) 접근 시 정상 처리(`200`) 확인

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

# 7주차: REST API와 JSON

## 핵심 학습 내용

- 웹 구현 방식 (SSR vs CSR)
  - API는 프로그램끼리 JSON 데이터를 주고받는 약속으로, 서버 1대로 웹·모바일 앱 등 다양한 클라이언트(1:N)와 연동 가능
  - SSR은 서버가 완성된 HTML 화면을 만들어 응답하고, CSR은 서버가 JSON 데이터만 응답해 프론트엔드가 필요한 부분만 갱신
  - 실무에서는 일반 웹 화면(SSR)과 앱·외부 연동(REST API)을 목적에 맞게 혼용

- REST 규칙과 JSON
  - URL로 자원을 표현하고 HTTP 메서드(`GET`, `POST`, `PATCH`, `DELETE`)로 행위를 구분하는 설계 방식
  - `@RestController`는 뷰 이름(HTML) 대신 자바 객체를 반환하며, 스프링이 이를 자동으로 JSON(`{}`, `[]`)으로 변환

- DTO 분리를 통한 데이터 제어
  - `Member` 엔티티를 직접 반환하면 `password` 해시까지 노출되므로 응답 전용 DTO(`MemberResponse` record)를 분리해 필요한 필드(`id`, `username`, `name`, `role`)만 반환
  - `MemberForm`(요청 DTO): 회원가입 입력 수신 (`role` 필드를 제외해 권한 조작 방지)
  - `RoleRequest`(요청 DTO): 권한 변경 요청 JSON(`{"role": "..."}`) 수신

- 인증 방식과 Spring Security 설정
  - 브라우저는 세션 쿠키(`JSESSIONID`)를 사용하지만, 외부 앱이나 Postman은 요청 헤더에 `Authorization: Basic <Base64(id:pw)>`를 포함해 인증 (실서비스에서는 HTTPS 필수)
  - `SecurityConfig` 설정: HTTP Basic 인증 활성화, `/api/**` 경로의 CSRF 검사 제외, 미인증 API 요청 시 `302` 리다이렉트 대신 `401` 반환, `/api/admin/**`의 `ADMIN` 권한 제한

- HTTP 상태 코드와 `ResponseEntity`
  - `200 OK`: 조회 및 권한 수정 성공
  - `201 Created`: 회원 등록 성공 (`Location` 헤더 포함)
  - `204 No Content`: 회원 삭제 성공 (응답 본문 없음)
  - `400 Bad Request`: 필수 값 누락, 중복 아이디, 잘못된 권한 값, 본인 권한 변경·삭제 시도
  - `401 Unauthorized`: 인증 정보 누락 또는 비밀번호 불일치
  - `403 Forbidden`: 일반 계정(`USER`)의 관리자 API 접근
  - `404 Not Found`: 존재하지 않는 회원 ID 조회

## 실습 및 구현 활동

- `MemberApiController`를 생성하고 `GET /api/hello`에서 `Map` 반환을 통한 JSON 응답 확인 및 `SecurityConfig` 전체 접근 허용(`permitAll()`) 설정
- `GET /api/me` 구현 시 엔티티 직접 반환으로 인한 비밀번호 해시 노출 문제를 `MemberResponse` record DTO 적용으로 개선
- Postman API 호출 테스트를 위해 `SecurityConfig`에 Basic 인증, `/api/**` CSRF 제외, `401` 진입점 설정 적용
- `AdminApiController`에 관리자 회원 관리 CRUD API 구현 (`GET /api/admin/members`, `GET /api/admin/members/{id}`, `POST /api/admin/members`, `PATCH /api/admin/members/{id}/role`, `DELETE /api/admin/members/{id}`) 및 유효성·권한·본인 계정 예외 처리
- `AdminController`에 `/members-api` 경로를 연결하고 `admin/members-api.html`에서 JavaScript `fetch`로 새로고침 없는 비동기 CRUD 동작 및 HTTP 상태 코드를 검증한 뒤 Git 커밋·푸시 완료

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

## 9주차: 게시판 CRUD와 본인 확인

### 1. 주요 학습 내용
- 게시판 구조와 CRUD 방식
  - 게시판 핵심 구성: 공지사항·자유게시판·Q&A 등 SSR(Server Side Rendering) 웹 서비스의 기본 요소로, 게시글 CRUD(쓰기·읽기·수정·삭제)와 함께 작성자 연결, 본인 확인(권한), 없는 글 안내(`404`)가 필수적으로 요구됨
  - HTML Form 기반 CRUD 매핑: 브라우저 `<form>` 태그는 `GET`·`POST`만 전송할 수 있으므로 REST API(`PATCH`·`DELETE`)와 달리 수정·삭제도 별도 경로의 `POST` 요청으로 처리함
    1. 쓰기(Create): `POST /board/write` → `save()` (`INSERT`, `id == null`)
    2. 목록(Read): `GET /board` → `findAll()` (`SELECT`)
    3. 상세(Read): `GET /board/{id}` → `findById()` (`SELECT ... WHERE id`)
    4. 수정(Update): `POST /board/{id}/edit` → `save()` (`UPDATE`, `id != null`)
    5. 삭제(Delete): `POST /board/{id}/delete` → `delete()` (`DELETE`)
- 게시글과 작성자 연관관계 (`@ManyToOne`)
  - 객체 참조 기반 설계: 작성자 아이디를 문자열로 저장하지 않고 `Member` 엔티티와 `@ManyToOne(fetch = FetchType.LAZY)` 및 `@JoinColumn(name = "member_id")`로 연결해 게시글 기준 N:1(회원 기준 1:N) 관계를 구성
  - 외래 키(FK) 및 지연 로딩: DB `posts` 테이블의 `member_id` 외래 키 제약조건으로 존재하지 않는 회원 ID 저장을 차단하고, `post.getAuthor().getName()`으로 최신 회원 정보를 조회하며 `FetchType.LAZY`로 불필요한 즉시 조회를 줄임
- JPA 변경 감지(Dirty Checking)와 `save()` 동작
  - 변경 감지(Dirty Checking): 영속성 컨텍스트의 1차 캐시와 스냅샷을 비교해 조회된 엔티티의 필드 값을 변경하면 트랜잭션 커밋 시 `UPDATE` SQL이 자동 생성·실행됨
  - `save()` 분기 기준: 엔티티의 `id` 값이 없으면(`null`) `INSERT`, 기존 `id` 값이 존재하면 `UPDATE` 쿼리를 수행함
- 게시판 보안 위협과 서버 측 본인 확인
  - 접근 제어 실패(OWASP A01) 대응: 프론트엔드 화면에서 수정·삭제 버튼만 숨기면 URL(`/board/{id}/edit`) 직접 입력으로 타인의 글을 무단 수정·삭제할 수 있으므로 서버 서비스 계층에서 작성자 검증이 필수임
  - 권한 정책 및 이중 검증: URL 규칙(`SecurityConfig`)만으로는 게시글별 작성자를 판별할 수 없어 `PostService`에서 `SecurityContextHolder`의 로그인 사용자와 게시글 작성자를 비교하며, 수정은 작성자 본인만, 삭제는 본인 또는 관리자(`ROLE_ADMIN`)만 허용하고 권한 없을 시 `AccessDeniedException`(`403 Forbidden`)을 발생시킴

### 2. 실습 및 활동 내용
- 프론트엔드 템플릿 적용 및 인터페이스 확인
  - 게시판 화면(`templates/board/list.html`, `detail.html`, `form.html`), 404 에러 페이지(`templates/error/404.html`), 스타일시트(`static/css/board.css`)를 복사하고 `templates/index.html`에 `게시판` 메뉴를 추가
  - 뷰와 컨트롤러 간 전달 모델 속성(`posts`, `post`, `postForm`, `postId`, `error`) 규약 확인
- 게시글 엔티티(`Post.java`) 생성 및 DB 매핑 검증
  - `com.example.demo.model.domain.Post` 클래스에 `id`, `title`, `content`, `author`(`@ManyToOne`), `createdAt`, `updatedAt`, `viewCount` 필드 정의
  - 애플리케이션 재시작 후 Hibernate DDL 로그와 MySQL `posts` 테이블 및 `member_id` 외래 키(`FK`) 생성 확인
- 글쓰기·목록·상세 조회 및 접근 권한 설정
  - `PostForm` DTO를 생성해 `title`과 `content`만 입력받고 작성자(`author`)는 서버에서 로그인한 회원으로 지정해 작성자 위변조 차단
  - `PostRepository`(`JpaRepository<Post, Long>`)와 `PostService`를 구현해 공백·100자 길이 제한 유효성 검증(`validate`), 게시글 저장(`write`), `id` 내림차순 목록 조회(`findAll`), 단건 조회 및 미존재 게시글 `404`(`ResponseStatusException`) 예외 처리 구현
  - `BoardController`(`GET /board`, `GET/POST /board/write`, `GET /board/{id}`) 작성 및 `SecurityConfig`에 `.requestMatchers("/board", "/board/{id:\\d+}").permitAll()`을 추가해 목록과 숫자 ID 상세 경로만 비로그인 허용하고 글쓰기는 인증을 요구하도록 설정
- 게시글 수정·삭제 및 서버 측 본인 확인 구현
  - `postId` 전달 여부에 따라 `board/form.html` 하나를 글쓰기와 수정 화면으로 공용화하고 `BoardController`에 `GET/POST /board/{id}/edit`, `POST /board/{id}/delete` 경로 추가
  - `PostService`에 `SecurityContextHolder` 기반 `checkWriter()`와 `isAdmin()`을 구현해 수정(`findForEdit`·`edit`)은 작성자 본인만, 삭제(`delete`)는 본인 또는 관리자만 수행하도록 이중 보안 검증 적용
- 통합 테스트 및 Git / GitHub 연동
  - 비로그인 목록 조회 → 로그인 글쓰기 → 내 글 수정 → 타인 글 수정 시 `403` 차단 → 관리자 삭제까지 전체 시나리오 테스트 및 주요 오류 원인(CSRF `th:action`, URL 패턴 `{id:\\d+}`, 외래 키 삭제 제약 등) 점검
  - `README.md` 작성 후 변경된 소스 코드를 GitHub 원격 저장소에 Commit 및 Push 진행 (게시글 데이터는 MySQL DB에 저장되고 소스 코드만 Git에 업로드됨을 확인)

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

## 10주차: 게시판 페이징, 검색 및 댓글 기능 구현

### 학습 내용

- 페이징 전략
  - 대량 데이터 조회 시 서버 부하와 렌더링 지연을 줄이기 위한 분할 조회 방식(페이지 번호, 더보기 버튼, 무한 스크롤) 비교
  - Spring Data JPA의 Pageable 요청과 Page, Slice 반환 타입의 차이(count 쿼리 실행 여부) 및 OFFSET 기반 페이징의 성능 한계 이해
- 검색과 SQL 인젝션 방어
  - 서비스 규모별 검색 방식(LIKE, FULLTEXT, Elasticsearch) 비교
  - JPQL(@Query) 작성법 및 파라미터 바인딩(:keyword)을 통한 SQL 인젝션 방어 원리 학습
- 댓글 연관관계 및 무결성 관리
  - 게시글(Post)과 댓글(Comment) 간 1:N / N:1 양방향 연관관계 매핑과 지연 로딩(FetchType.LAZY) 동작 및 N+1 문제 개념 파악
  - POST 요청 후 새로고침으로 인한 중복 등록을 방지하는 PRG(Post-Redirect-Get) 패턴 적용
  - 외래 키 참조 무결성에 따른 연관 데이터 삭제 전략(CascadeType.REMOVE 동시 삭제 vs existsBy 기반 삭제 제한)

### 구현 내용

- 실습 환경 구성
  - 페이지네이션, 검색창, 댓글 영역이 포함된 템플릿(list.html, detail.html, board.css) 적용 및 테스트용 게시글 105개 SQL 데이터 적재
- 게시글 페이징 및 키워드 검색
  - PostService, BoardController에서 PageRequest.of(page, 10, Sort.by(DESC, "id"))를 이용해 최신순 10개 단위 페이지 조회 구현
  - PostRepository에 @Query JPQL을 작성해 제목과 내용 통합 검색을 구현하고, 검색어(keyword) 유무에 따른 조회 분기 및 페이지 이동 시 검색어 유지 처리
- 댓글 조회, 작성 및 삭제
  - Comment 엔티티(post_id, member_id 외래 키 매핑, FetchType.LAZY) 및 게시글별 오름차순 조회(findByPostOrderByIdAsc) 구현
  - 댓글 길이(1~500자) 검증, Principal 기반 작성자 자동 설정, 등록 후 PRG 리다이렉트(#comments) 적용
  - 댓글 작성자 본인 또는 관리자(ROLE_ADMIN)만 삭제할 수 있도록 권한을 검증하고, 미충족 시 403 예외 처리
- 연관 데이터 무결성 처리 및 마무리
  - Post 엔티티에 cascade = CascadeType.REMOVE를 설정해 댓글이 있는 게시글 삭제 시 외래 키 오류를 해결하고 순환 참조 방지(@ToString.Exclude 등) 적용
  - 게시판 목록(list.html)에 게시글별 댓글 수 표시 활성화
  - PostRepository, CommentRepository에 existsByAuthor를 추가해 작성한 글이나 댓글이 있는 회원의 삭제를 사전 차단(400 예외 처리)
  - 전체 기능 통합 테스트 후 Git 커밋 및 GitHub 원격 저장소 푸시

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

# 11주차: 파일 업로드, 신청 바구니와 트랜잭션

과목: 자바웹프로그래밍(2)
주제: 기존 게시글(Post)을 특강·스터디 모집 게시판으로 확장하고, 포스터 이미지 업로드, 세션 기반 신청 바구니, @Transactional을 활용한 일괄 신청 확정 기능 구현

## 핵심 학습 개념

- 파일 업로드 및 보안 (MultipartFile, FileStore)
  - 저장 분리: 서버 로컬 외부 폴더(uploads/)에 파일을 저장하고 DB에는 파일명만 기록하여 배포(jar) 및 Git 관리와 분리
  - 업로드 보안 4원칙: 허용 이미지 확장자(jpg, png, gif, webp) 제한, 파일 앞부분 매직 바이트 검사, UUID 기반 파일명 재설정, 정적 리소스(static/) 외부 경로 분리
  - 용량 제한: 브라우저 JS 사전 검증과 서버 설정(파일당 5MB, 요청당 10MB)을 병행하고 초과 시 413 에러 페이지 응답

- 세션 기반 신청 바구니 (HttpSession)
  - 서버 세션 보관: 브라우저는 JSESSIONID 쿠키만 유지하고, 서버 세션에 LinkedHashSet<Long> 형태로 모집글 ID만 중복 없이 순서대로 저장
  - 실시간 잔여석 검증: 바구니에는 글 번호만 담고 실제 신청 가능 인원은 조회 및 확정 시점에 DB에서 다시 계산

- 트랜잭션(@Transactional)과 JPA 영속성 컨텍스트
  - 원자성 보장: 여러 모집글에 대한 신청 내역(Enrollment) 저장과 모집글(Post) 신청 인원 증가를 하나의 작업 단위로 묶어 하나라도 실패하면 전체 롤백
  - 프록시 동작 주의사항: 체크 예외(IOException 등)는 기본 롤백 대상이 아니므로 RuntimeException 사용, 서비스 내부에서 예외를 catch로 삼키지 않고 전파, 같은 클래스 내부 호출(this) 시 프록시 미적용
  - 변경 감지(Dirty Checking): 트랜잭션 내 영속 상태 엔티티는 필드 값 변경만으로 커밋 시 자동 UPDATE 쿼리 실행

## 주요 실습 및 구현 내용

- 모집글 확장 (Post)
  - Post 엔티티에 정원(capacity), 신청 인원(appliedCount), 포스터 파일명(posterFile) 필드와 상태 확인 메서드(isRecruit, isFull, getRemaining) 추가
  - PostForm 및 PostService에 모집 정원(1~100명) 유효성 검증 구현

- 포스터 이미지 업로드 및 서빙
  - PostForm에 MultipartFile을 추가하고 PostService.write()에서 FileStore.save() 연동
  - WebConfig에서 /uploads/** 경로를 외부 uploads/ 폴더로 매핑하고 SecurityConfig에서 비로그인 조회 허용
  - application.properties 용량 제한 설정 및 413 예외 처리 확인

- 세션 기반 신청 바구니 (CartController)
  - 세션을 활용한 모집글 담기(POST /cart/{postId}, 일반 글 차단 및 PRG 패턴 적용), 빼기(POST /cart/{postId}/remove), 바구니 조회(GET /cart) 구현
  - 브라우저별 세션 격리 동작 확인

- 신청 내역 저장 및 일괄 확정 (Enrollment)
  - Enrollment 엔티티(Member, Post 연관관계) 및 중복 신청 여부(existsByMemberAndPost)와 내 신청 내역 조회를 위한 EnrollmentRepository 작성
  - EnrollmentService.confirm()에서 중복 신청 및 정원 초과를 검증한 뒤 신청 내역 저장과 appliedCount 증가 처리
  - RedirectAttributes의 FlashAttribute로 확정 성공/실패 안내 메시지 전달

- 트랜잭션 적용 및 마무리
  - EnrollmentService.confirm()에 @Transactional을 적용하여 중간에 정원 마감 예외 발생 시 앞선 신청 내역까지 모두 롤백되는지 검증
  - .gitignore에 uploads/ 경로를 추가하여 업로드 파일이 저장소에 올라가지 않도록 설정 후 GitHub 반영

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

# 12주차: WebSocket과 STOMP를 활용한 실시간 알림 및 잔여 좌석 동기화

## 학습 내용

- 실시간 웹의 개념과 구현 방식 비교
  - 기존 HTTP는 브라우저가 요청해야 서버가 응답하지만, 실시간 웹은 서버가 변경 사항을 먼저 브라우저에 전달함
  - Polling(일정 주기마다 요청), Long Polling(변경 시까지 응답 보류), SSE(서버 → 브라우저 단방향 스트리밍), WebSocket(최초 HTTP 업그레이드 후 양방향 연결 유지)의 동작 방식과 장단점 비교

- WebSocket 및 STOMP 아키텍처
  - 초기 HTTP 요청(Upgrade: websocket)에 서버가 101 Switching Protocols로 응답하면 이후 양방향 통신 연결을 유지함
  - STOMP(@EnableWebSocketMessageBroker)를 통해 발행(Publish)과 구독(Subscribe) 기반의 메시징 구조를 구성함
  - 전체 브로드캐스트(/topic/seats, convertAndSend)와 로그인 세션 기반 특정 사용자 개인 알림(/user/queue/notifications, convertAndSendToUser)을 구분해 처리함
  - 단일 서버 및 학습 환경에는 메모리 기반 simpleBroker를 사용하고, 다중 서버 환경에서는 RabbitMQ 등 외부 브로커 연동이 필요함

- Java record 기반 메시지 DTO
  - Java 16+의 불변 데이터 클래스인 record를 활용해 전송 후 값이 바뀌지 않는 메시지 객체(SeatMessage, Notification)를 간결하게 정의함

- 트랜잭션 이벤트 기반 메시지 전송(@TransactionalEventListener)
  - 트랜잭션 내부에서 실시간 메시지를 즉시 발송하면 DB 롤백 시 이미 전송된 메시지가 취소되지 않아 화면과 DB 데이터가 불일치하는 유령 메시지 문제가 발생함
  - 서비스에서는 ApplicationEventPublisher로 이벤트만 발행하고, @TransactionalEventListener(AFTER_COMMIT)에서 DB 커밋이 완료된 직후에만 메시지를 전송하도록 분리함 (호출 메서드에 @Transactional이 있어야 리스너가 동작함)

## 실습 및 활동 내용

- 제공된 정적 리소스(stomp.umd.min.js, realtime.js, board.css)와 화면 템플릿(list.html, detail.html, cart.html)을 프로젝트에 반영
- pom.xml에 spring-boot-starter-websocket 의존성을 추가하고, WebSocketConfig에서 엔드포인트(/ws)와 브로커 경로(/topic, /queue, /user) 설정 (동일 출처 정책 유지를 위해 setAllowedOrigins("*") 미사용)
- SecurityConfig에서 /ws 경로를 permitAll()로 허용해 비로그인 사용자도 실시간 잔여 좌석을 확인할 수 있도록 구성하고, 개발자 도구(Network → ws)에서 101 Switching Protocols 및 CONNECT/CONNECTED/SUBSCRIBE 프레임 확인
- SeatMessage record를 작성하고 EnrollmentService.confirm()에서 /topic/seats로 잔여 좌석 정보를 전송해 다중 브라우저 환경에서 새로고침 없이 남은 자리가 즉시 갱신되도록 구현
- 정원 마감 롤백 시 유령 메시지가 발생하는 문제를 해결하기 위해 RealtimeNotifier 컴포넌트를 생성하고, @TransactionalEventListener(AFTER_COMMIT)를 적용해 커밋 완료 시점에만 메시지를 전송하도록 리팩토링
- Notification record를 작성하고, 신청자와 모집글 작성자가 다른 경우에만 /user/queue/notifications로 개인 알림을 전송해 작성자 화면의 우측 하단 토스트 알림, 종 배지 표시, 클릭 시 모집글 상세 이동 기능 검증
- 정상 신청, 정원 마감 롤백, 비로그인 조회, 본인 글 신청 시 알림 제외 시나리오 테스트 후 GitHub 저장소에 커밋 및 푸시

ㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡㅡ

## 13주차: 동시성 제어와 선착순 신청

- 학습 내용
  - 선착순 서비스와 동시성 문제
    - 정해진 시각에 다수의 요청이 동시에 유입되면 단건 테스트에서는 발견되지 않던 동시성 버그가 발생함
    - 정원 초과: 여러 요청이 마감 검사를 동시에 통과하여 정원보다 많은 인원이 신청됨
    - 데이터 불일치(갱신 분실): applied_count와 실제 enrollments 테이블의 신청 레코드 수가 일치하지 않음
    - 교착 상태(Deadlock, 500 오류): 신청 INSERT의 외래 키 읽기 잠금과 인원 UPDATE의 쓰기 잠금이 서로 대기하며 트랜잭션이 강제 롤백(CannotAcquireLockException)됨
    - 중복 신청: 동일 회원의 동시 다중 요청이 중복 검사(existsByMemberAndPost)를 동시에 통과하여 중복 데이터가 저장됨
  - 동시성 제어 방식과 잠금 전략
    - 경쟁 상태(Race Condition): 조회, 마감 검사, 저장 및 인원 증가 사이에 다른 요청이 개입하면서 실행 순서에 따라 결과가 달라지는 현상
    - 낙관적 잠금(@Version) vs 비관적 잠금(FOR UPDATE): 충돌이 잦은 선착순 서비스에서는 낙관적 잠금 사용 시 대량의 실패가 발생하므로, 조회 시점부터 배타적 잠금(PESSIMISTIC_WRITE)을 거는 비관적 잠금이 적합함
    - 스냅숏 읽기와 DB UNIQUE 제약: MySQL 기본 격리 수준(REPEATABLE READ)의 일반 SELECT는 스냅숏을 읽으므로, 애플리케이션 검사 외에 DB 복합 유니크 제약(UNIQUE(member_id, post_id))을 최후의 방어선으로 함께 적용해야 함
    - 다중 서버 환경 고려: 자바 synchronized는 단일 JVM 내에서만 동작하므로 다중 서버 환경에서는 DB 잠금과 UNIQUE 제약(또는 Redis 분산 잠금)을 활용해야 함

- 실습 및 구현 내용
  - 동시성 테스트 환경 구성 및 API 구현
    - 동시 신청 실험용 화면(/rush.html, rush.js)과 테스트 SQL(13주차_동시성테스트.sql)을 적용해 테스트 계정(user01~user30) 및 선착순 모집글(정원 1명·5명) 데이터 생성
    - EnrollmentApiController에 Basic 인증 기반 POST /api/enrollments?postIds=... 엔드포인트를 구현하고 기존 신청 확정 로직(confirm())과 연동
    - EnrollmentService에 서버 측 모집글 여부(isRecruit()) 검증을 추가하고, ApiExceptionHandler에서 IllegalStateException 발생 시 409 Conflict와 에러 메시지를 반환하도록 전역 예외 처리 구현
  - 동시성 문제 재현 및 해결 검증
    - 30명 동시 신청 테스트를 실행해 정원 초과, applied_count 불일치, Deadlock(500 오류) 현상을 재현하고 DB 조회 쿼리로 원인 확인
    - PostRepository에 @Lock(LockModeType.PESSIMISTIC_WRITE)를 적용한 findByIdForUpdate()를 추가하고 EnrollmentService에 반영해 순차 처리 및 교착 상태 해결 검증
    - Enrollment 엔티티에 member_id, post_id 복합 유니크 제약(@UniqueConstraint)을 추가하고, 중복 저장 시 발생하는 DataIntegrityViolationException을 IllegalStateException(409 Conflict)으로 변환하여 동일 회원 중복 신청 차단 검증