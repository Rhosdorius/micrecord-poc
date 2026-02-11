# Text To Speech Automation Test

Automated UI testing for:
https://mirecord-poc.vercel.app/

Built using:

- Java 17
- Maven
- Playwright 1.42.0
- JUnit 5.10.1

---

# Prerequisites

Ensure the following are already available:

- Java 17
- Maven
- Playwright browsers installed
- Internet connection

Verify:

```
java -version
mvn -version
```

---

# Test Cases

## 1️⃣ Positive Test – Valid Text

Function:
`testTextToSpeechConversion()`

What it validates:
- Enter valid text
- Click convert
- Verify `speechSynthesis.speaking === true`
- Wait until speaking finishes

Run only this test:

```
mvn -Dtest=TextToSpeechTest#testTextToSpeechConversion test
```

---

## 2️⃣ Negative Test – Empty Input

Function:
`testTextToSpeechWithEmptyInput()`

What it validates:
- Click convert without entering text
- Ensure speaking does NOT start

Run only this test:

```
mvn -Dtest=TextToSpeechTest#testTextToSpeechWithEmptyInput test
```

---

## 3️⃣ Spam Click Protection Test

Function:
`testSpamClick()`

What it validates:
- Enter valid text
- Click convert 5 times rapidly
- Ensure only one speech process runs
- Ensure no duplicate speech queue

Run only this test:

```
mvn -Dtest=TextToSpeechTest#testSpamClick test
```

---

# Run All Tests

```
mvn test
```

---

# Notes

- Speech verification is based on:
  `window.speechSynthesis.speaking`
- Headed mode is recommended if you want to hear the voice.
- Uses Page Object Model (POM) structure.

---

Project Info:

Group ID: `com.sunnygro`  
Artifact ID: `micrecord-poc`  
Java Version: `17`
