# ZF-3 Test Gaps

| Behaviour | Existing test | Gap | Test to add |
|---|---|---|---|
| Page loads in Chrome, Edge, and Firefox | `ac004_modernBrowserStandardsWithoutExternalDependencies` | It checks standards but never launches or inspects a browser | Open `index.html` in Chrome, Edge, and Firefox and assert the H1 is visible and viewport-centered |
| Page remains centered at responsive widths | `ac003_messageIsCenteredHorizontallyAndVertically` checks CSS properties | Source assertions do not exercise layout at real viewport sizes | Render representative mobile and desktop viewports and assert the H1 position |
| Browser-parsed exact message | `ac002_messageIsAnH1WithExactText` regex checks markup | It does not prove the browser DOM text or visibility | In a browser, read the H1 DOM text and assert it equals `Hello Zerovity` |
