# Evidence

| AC | check | result | file |
|---|---|---|---|
| AC-001 | HTML5 doctype and UTF-8 declaration test | source-proven; Maven execution blocked | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |
| AC-002 | Exact text in H1 test | source-proven; Maven execution blocked | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |
| AC-003 | Flexbox horizontal and vertical centering test | source-proven; Maven execution blocked | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |
| AC-004 | Standards-based compatibility test approved for AC-004 | source-proven; Maven execution blocked | `src/test/java/com/example/helloworld/StaticHtmlPageTests.java` |

## Implementation

- Created `index.html` with HTML5 doctype, UTF-8 encoding, viewport metadata, centered flexbox layout, and an H1 containing `Hello Zerovity`.
- Added JUnit tests for the static page requirements.
- AC-004 was narrowed according to the approved answer to standards-based compatibility instead of real-browser rendering.

## Diff Summary

- `index.html`
- `src/test/java/com/example/helloworld/StaticHtmlPageTests.java`
- `.zerovity/out/result.json`
- `.zerovity/out/evidence.md`
- `.zerovity/out/validation.log`
