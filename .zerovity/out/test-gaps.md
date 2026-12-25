# ZF-3 Test Gaps

| Behaviour | Existing test | Gap | Test to add |
|---|---|---|---|
| Page loads in Chrome, Edge, and Firefox | `ac004_pageUsesStandardsWithoutExternalDependencies` checks standards and absent external dependencies | It does not render or inspect the page in any browser | Open `index.html` in available Chrome, Edge, and Firefox automation and assert the H1 is visible and positioned at the viewport center |
| Page remains visible when viewport is resized | `ac003_messageIsCenteredHorizontallyAndVertically` checks CSS properties | It does not exercise narrow or large viewports | Add responsive rendering assertions at representative mobile and desktop viewport sizes |
| Exact message content | `ac002_messageIsAnH1WithExactText` regex checks source markup | It does not prove what a browser displays, including whitespace normalization | Use DOM text assertions to require the exact H1 text after browser parsing |
