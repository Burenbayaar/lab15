# Lab 15 — Git Workflow + GitHub Actions CI/CD

F.CSM311 Программ хангамжийн бүтээлт

## Байгаа файлууд

```
.
├── pom.xml                              ← JaCoCo ≥70% gate нэмэгдсэн (Даалгавар 5)
├── .github/
│   ├── workflows/
│   │   ├── ci.yml                       ← CI pipeline, matrix Java 17+21 (Даалгавар 1, 3, 5)
│   │   └── release.yml                  ← Tag-triggered release (Бонус 4)
│   └── dependabot.yml                   ← Auto dependency updates (Бонус 1)
└── src/
    ├── main/java/lab/
    │   ├── Calculator.java
    │   └── StringUtils.java             ← reverse() нэмэгдсэн (Даалгавар 2)
    └── test/java/lab/
        ├── CalculatorTest.java
        └── StringUtilsTest.java         ← 11 тест (Даалгавар 2)
```

## Локал байдлаар ажиллуулах

```bash
mvn -B clean verify
# Coverage report: target/site/jacoco/index.html
```

## Даалгавруудын хураангуй

| # | Даалгавар | Файл |
|---|-----------|------|
| 1 | Анхны CI pipeline | `.github/workflows/ci.yml` |
| 2 | Feature branch: `reverse()` + тестүүд | `StringUtils.java`, `StringUtilsTest.java` |
| 3 | Matrix build (Java 17 + 21) | `ci.yml` → `strategy.matrix` |
| 4 | Branch protection rule | GitHub Settings (screenshot авах) |
| 5 | JaCoCo ≥70% coverage gate | `pom.xml`, `ci.yml` artifact upload |
| 6 | Peer review | PR дотор review хийх |
| Бонус | Dependabot + Release workflow | `.github/dependabot.yml`, `release.yml` |
