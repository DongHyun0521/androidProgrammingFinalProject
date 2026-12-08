# 가계부 Android 앱 (Kotlin)

수입과 지출을 기록하고, 전체 합계로 흑자·적자를 바로 보여 주는 Android 가계부 앱입니다.
한성대학교 안드로이드 프로그래밍 기말 프로젝트(2024년 1학기)입니다.

## 주요 기능
- **수입 / 지출 입력**: 날짜·시간·금액·내용을 입력해 저장합니다. 지출은 음수로 저장해 한 번에 합산합니다.
- **내역 목록**: 날짜·시간 순으로 정렬한 내역을 RecyclerView로 보여 줍니다. 수입은 파란색, 지출은 빨간색입니다.
- **합계 표시**: 전체 합계와 함께 흑자 / 적자 / 수지평형을 색으로 구분해 표시합니다.
- **로컬 저장**: Room 데이터베이스에 저장해 앱을 다시 켜도 내역이 남습니다.

## 기술 스택
- Kotlin, Android SDK 34 (minSdk 24)
- Jetpack Navigation (Fragment 화면 전환), Room (+ KSP), Coroutines (`lifecycleScope`)
- RecyclerView, Material Components

## 구조
```
app/src/main/java/com/example/finalproject/
├── MainActivity.kt              # Toolbar + NavHostFragment
├── HomeFragment.kt              # 내역 목록, 합계, 흑자/적자 표시
├── IncomeFragment.kt            # 수입 입력
├── ExpenditureFragment.kt       # 지출 입력
├── IncomeModifyFragment.kt      # 수입 수정 화면
├── ExpenditureModifyFragment.kt # 지출 수정 화면
├── AccountBookAdapter.kt        # RecyclerView 어댑터
└── data/
    ├── Item.kt                  # AccountBook 엔티티
    ├── ItemDao.kt               # 조회(정렬) / 추가 / 수정 / 삭제
    └── ItemRoomDatabase.kt      # Room DB 싱글턴
```

## 실행 방법
Android Studio에서 프로젝트를 열고 Gradle 동기화 후 에뮬레이터나 기기에서 실행합니다.

## 남은 과제
- 수정 화면(Fragment)과 DAO의 수정·삭제 함수는 만들어 두었지만, 목록 항목을 눌러 수정 화면으로 들어가는 연결은 완성하지 못했습니다.
- 입력값이 비어 있을 때의 예외 처리가 필요합니다.
