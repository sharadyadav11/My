# Evidence

| AC | check | result | file |
|---|---|---|---|
| AC-001 | HTML5 doctype and UTF-8 declaration test | unproven - Maven execution blocked | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |
| AC-002 | Exact text in H1 test | unproven - Maven execution blocked | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |
| AC-003 | Flexbox horizontal and vertical centering test | unproven - Maven execution blocked | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |
| AC-004 | Modern-browser standards test: responsive viewport, standard flexbox/CSS, no scripts or external resources | blocked: the finding requires real-browser coverage or an approved spec narrowing | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |

## Implementation

- Created `index.html` with HTML5 doctype, UTF-8 encoding, viewport metadata, centered flexbox layout, and an H1 containing `Hello Zerovity`.
- Added JUnit tests for the static page requirements.

## Diff Summary

- `index.html`
- `src/test/java/com/example/helloworld/StaticHtmlPageTests.java`
- `.zerovity/out/result.json`
- `.zerovity/out/evidence.md`
- `.zerovity/out/validation.log`
