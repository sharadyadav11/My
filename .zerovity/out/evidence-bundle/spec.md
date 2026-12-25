# ZF-3: Display Hello Zerovity

## 1. Overview
Create a simple HTML web page that displays the text "Hello Zerovity".

## 2. Objective
Develop a static HTML page that displays the message "Hello Zerovity" when opened in a web browser.

## 3. Functional Requirements

### FR-001: HTML Page
- Create a file named `index.html`.
- Use HTML5 standards.
- The page must load successfully in a web browser.

### FR-002: Display Message
- Display the exact text: "Hello Zerovity".
- The text must be visible when the page loads.
- The text should be displayed in the center of the page.
- Use an H1 heading for the message.

## 4. Non-Functional Requirements
- The page must be responsive.
- The page must work in modern browsers.
- No external libraries or frameworks are required.
- No backend services are required.
- No JavaScript is required.

## 5. Technical Requirements
- Technology: HTML5 and CSS3
- File name: `index.html`
- Encoding: UTF-8
- Page title: Hello Zerovity

## 6. Expected Implementation

```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hello Zerovity</title>
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            font-family: Arial, sans-serif;
        }
    </style>
</head>
<body>
    <h1>Hello Zerovity</h1>
</body>
</html>
```

## 7. Acceptance Criteria

### AC-001: Page Loads
Given the user opens `index.html` in a browser,
When the page finishes loading,
Then the page must display successfully.

### AC-002: Message Display
Given the HTML page is loaded,
When the user views the page,
Then the exact text "Hello Zerovity" must be visible.

### AC-003: Center Alignment
Given the HTML page is loaded,
When the message is displayed,
Then it must appear centered horizontally and vertically.

### AC-004: Browser Compatibility
Given the user opens the page in Chrome, Edge, or Firefox,
Then the message must display correctly.

## 8. Deliverables
- `index.html`
- A working HTML page displaying "Hello Zerovity".

## 9. Definition of Done
- HTML file is created.
- Message is displayed correctly.
- All acceptance criteria are satisfied.
- No browser console errors.
