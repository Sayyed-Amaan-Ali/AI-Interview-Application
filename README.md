# AI-Based Virtual Interview System (AVIS)

AVIS is an AI-assisted virtual interview platform designed to evaluate candidates' technical responses and support interview integrity through an externally integrated AI proctoring service.

The platform combines structured technical answer evaluation, interview management, and proctoring results to provide recruiters with a consolidated view of candidate performance.

## Repository Structure

```text
AVIS/
├── Backend/
│   └── Spring Boot application
│       ├── Session management
│       ├── REST APIs
│       ├── Question management
│       ├── Answer evaluation
│       ├── Proctoring service integration
│       └── Result aggregation
│
├── Frontend/
│   └── React application
│       ├── Candidate interview interface
│       └── Recruiter dashboard
│
└── README.md
```

## System Architecture

AVIS is organised around a React frontend and a Spring Boot backend. The backend manages interview workflows, evaluates candidate responses, and communicates with an externally hosted AI proctoring service.

```mermaid
flowchart TD
    A[Candidate] --> B[React Frontend]
    B --> C[Spring Boot Backend]

    C --> D[Question and Session Management]
    C --> E[Technical Answer Evaluation]
    C --> F[External AI Proctoring Service]

    D --> G[Result Aggregation]
    E --> G
    F --> G

    G --> H[Recruiter Dashboard]
```

## Core Features

### 1. Technical Answer Evaluation

AVIS uses a structured, three-dimensional evaluation approach to assess candidates' technical responses.

| Evaluation Dimension | Weight |
|---|---:|
| Conceptual Understanding | 35% |
| Technical Accuracy | 35% |
| Practical Applicability | 30% |

The scoring engine evaluates responses using techniques such as keyword coverage, technical concept matching, implementation-specific indicators, and misconception detection.

It also supports expertise-level calibration across Beginner, Intermediate, Advanced, and Expert levels.

### 2. AI-Assisted Proctoring Integration

The backend integrates with an external AI proctoring service to receive interview-integrity signals.

The proctoring service supports capabilities including:

- Facial identity verification.
- Multiple-face detection.
- Detection of potentially prohibited devices.
- Head-pose and attention monitoring.

Proctoring outputs are incorporated into the interview results to help recruiters review potential integrity concerns.

**Note:** The proctoring service's implementation and model files are maintained outside this repository.

### 3. Candidate Interview Interface

The React frontend provides the candidate-facing interview experience, including:

- Interview questions and session flow.
- Timed response submission.
- Text-based technical answers.
- Camera access for proctoring integration.

### 4. Recruiter Dashboard

The platform consolidates interview evaluation and proctoring information to help recruiters review candidate performance.

It provides access to:

- Individual question scores.
- Dimension-wise evaluation results.
- Overall candidate performance.
- Proctoring events and associated evidence.

## Technology Stack

| Component | Technologies |
|---|---|
| Frontend | React, JavaScript, HTML, CSS |
| Backend | Java, Spring Boot |
| Answer Evaluation | Rule-based scoring, keyword analysis, regex-based checks |
| Integration | REST APIs, external AI proctoring service |

## Research and Evaluation

The answer-evaluation approach was assessed using a manually annotated dataset of more than 1,000 question-answer pairs across Machine Learning and Web Development.

The proposed scoring engine achieved the following results:

| Metric | Result |
|---|---:|
| R² | 0.727 |
| MAE | 4.86 |
| RMSE | 6.19 |

The evaluation also compared the proposed approach with LLM-based and Sentence-BERT-based scoring baselines.

## Research Publication

**A Multi-Modal AI-Powered Framework for Realtime Proctoring in Secure Online Assessments**

IEEE publication.

[Read the publication](https://doi.org/10.1109/GTSS68743.2026.11679634)

## Project Objective

AVIS explores how structured technical evaluation and AI-assisted interview monitoring can be combined to make virtual technical interviews more consistent, informative, and easier for recruiters to assess.
