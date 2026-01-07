# School Health Screening Program Assistant

## Concept Note

### 1. Project Vision
The School Health Screening Program Assistant is a mobile application designed to digitize and streamline school health screenings in Rwanda. Our vision is to replace fragmented data collection methods with a unified, efficient, and reliable digital tool. This app will empower community health workers and school nurses to rapidly record, manage, and track essential health data for large groups of children, directly supporting Rwanda's Vision 2050 and national health goals by ensuring timely interventions for students.

### 2. The Problem
School health screening programs in Rwanda face significant data management challenges:

- **Fragmented Data Systems:** Health data is often collected using multiple tools—paper notebooks, Excel files on different computers, and SMS reports—creating disjointed and inconsistent records.
- **Manual Data Aggregation:** Community health workers and district officials spend excessive time manually compiling data from various sources for reports to the Rwanda Biomedical Centre (RBC) and Ministry of Health, leading to delays and potential errors.
- **Lost Historical Data:** Without a centralized digital system, tracking a child's health progress from primary through secondary school is difficult, as records remain scattered across different schools and yearly paper archives.
- **Delayed Intervention:** The time between identifying a health issue during screening and initiating follow-up care is prolonged due to inefficient data flow between schools, health centers, and district hospitals.

### 3. The Solution: Leveraging FHIR for Interoperable Health Data
This application directly addresses these challenges by using FHIR (Fast Healthcare Interoperability Resources) as its foundational data standard. FHIR's modern, RESTful API architecture allows us to unify school health data into a standardized format that seamlessly integrates with Rwanda's growing digital health ecosystem.

#### How FHIR Enables Our Core Features:

- **Unified Data Collection & Storage:**
  - **FHIR Resources Used:** Patient, Observation.
  - **Application:** Replaces scattered notebooks and Excel files. Each child is a FHIR Patient, and each screening result (vision test, deworming status, hygiene check) is a standardized FHIR Observation. This creates a single, reliable source of truth for a child's school health record.

- **Automated Reporting for RBC and Districts:**
  - **FHIR Resources Used:** Observation, Measure.
  - **Application:** Eliminates manual data compilation. District health officers can generate real-time reports on deworming coverage or vision problems across sectors by directly querying the FHIR server, aligning with Rwanda's data-driven health management goals.

- **Seamless Integration with Health Centers:**
  - **FHIR Resources Used:** ServiceRequest.
  - **Application:** When a school nurse identifies a child needing specialist care, they can create a digital FHIR ServiceRequest (referral). This referral can be electronically sent to the nearest health center, ensuring continuity of care and reducing dropout from the referral system.

- **Longitudinal Child Health Tracking:**
  - **FHIR Resources Used:** Patient, Observation.
  - **Application:** Provides a continuous digital health timeline for a child as they progress through different schools. This helps in monitoring long-term trends, such as the impact of annual deworming or the early detection of vision deterioration.

### 4. Core Application Features
- **Rapid Bulk Data Entry:** Intuitive forms for quickly recording screening results for an entire classroom.
- **Child Profile Management:** Easy creation and lookup of child records, reducing duplicate entries.
- **Offline-First Functionality:** Conduct screenings in schools with limited internet connectivity, with automatic synchronization to the central FHIR server when a connection is available.
- **Real-Time Dashboards:** On-device and web-based summaries for school nurses and district officials to monitor screening coverage and health outcomes.
- **Integrated Referral System:** Digital referrals to local health centers, improving the follow-up process.

### 5. Technical Architecture
- **Frontend:** Android Native Application (Java in Android Studio)
- **Local Database:** SQLite with a FHIR-modeled schema for offline use in rural areas
- **Backend & Synchronization:** A lightweight service that syncs data with a central FHIR Server
- **FHIR Server:** A central server that stores data as standard FHIR resources, enabling interoperability with other systems like the Health Management Information System (HMIS)
- **Data Flow:** The app collects data offline and syncs with the FHIR server, transforming local records into universal FHIR resources for national reporting.
EOF