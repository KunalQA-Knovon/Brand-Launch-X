@E2E @Smoke
Feature: Brand LaunchX End to End

  As a user
  I want to add a country on the world map
  So that it appears in my map configuration

  Scenario: Login to CMS application
    Given the user launches the browser
    And the user opens the BrandLaunchX login page
    When the user logs in with valid admin credentials
    Then the user should be redirected to the World Map page

  @Skip
  Scenario: Add a country to the world map
    When the user selects a country
    And the user provides a valid sequence number
    Then the country should be added to the world map successfully


  Scenario: Add Brand Launch Details
    When the user selects the expected launch date
    And the user enters the launch budget amount
    And the user selects the launch budget currency
    And the user enters the first-year revenue forecast amount
    And the user selects the revenue forecast currency
    And the user clicks on the Next button
    Then the user should be navigated to the next page

  Scenario: Verify functional marketing tasks
    Given the user navigates to the Marketing section
    And the user selects the Marketing task
      | Situational Analysis: Competitive Intelligence and Landscape |
      | BRAND PLAN: Develop localised macro environment and healthcare landscape summary specific to the diease area and identify key barriers and drivers |
      | BRAND PLAN: Review and localise map of HCP & Payer landscape and identify key barriers and drivers |
      | TPP (Target Product Profile) |
      | Patient Segmentation |
      | Strategic Imperatives |
    Then the Marketing task should be selected



  @Skip
  Scenario: Verify launch localisation tasks
    Given the user is on the marketing tasks
    And the user navigates to the Launch Localisation section
    When the user selects GLOCAL global positioning and key message localisation
    And the user selects localisation of messaging and materials
    And the user selects CSS localisation and training-related tasks
    And the user selects required materials and CRM-related tasks
    Then the user clicks on the Create Launch Plan button

  @Skip
  Scenario: Verify Market Access strategy and value dossier tasks
    Given the user is on the launch localisation page and navigates to the Market Access section
    When the user expands Market Access: Strategy, Value Dossier and Pricing
    And the user select Market Access: Strategy
    And the user selects the following tasks of Market Access Strategy:
      | Identification of Comparator and End Point(s) requirements |
      | Workshop 1: Regional and LoC cross-functional review, gap analysis and risk assessment of GMAc Strategy and first draft of Global Value Dossier (GVD) |
      | Localise Market Access Strategy and pathway(s) |
      | AD BOARD: Test Version 1 Strategy/Pathway with Local Payer/Stakeholder/KOLs (AMNOG pathway only) |

    And the user expands Value Dossier, Evidence Generation & Value Communication
    And the user selects the following tasks of Value Dossier, Evidence Generation & Value Communication:
      | Workshop 2: Regional, Country and expert external support (Payer KOL / third party companies) attend workshop to review Phase 3 results and input on remaining gaps|
      | DOSSIER: Identify and engage local vendor/staff for P&R/HTA Dossier development |
      | Identify local Market Access data needs / gaps |
      | Customise GMAc - Cost Effectiveness & Budget Impact Model |
      | DOSSIER: Localise P&R/HTA dossier |
      | AD BOARD: Validate final local P&R/HTA dossier submission with local experts |

    And the user expands Pricing
    And the user expands Market Access: Payer Stakeholders
    Then the user selects Market Access: Payer Stakeholders tasks
      | DOSSIER: Localise P&R/HTA dossier |
      | AD BOARD: Validate final local P&R/HTA dossier submission with local experts |

  @Skip
  Scenario: Verify Regulatory Team task
    When the user selects Regulatory Strategy
    And the user selects regulatory task
      | Regulatory Input Into Launch Planning |
      | Product Information                  |
      | Notifications and Product Catalogue |
      |External Regulatory Materials Review |
      |Post-Approval Commitments|
    Then the Regulatory Team task should be selected


  @Skip
  Scenario Outline: Verify medical affairs task
    Given the user is on regulatory team task and moved on medical affairs task
    When the user selects HCP Engagement and Education
    And the user selects medical affairs task "<TaskName>"
    Then the medical affairs task "<TaskName>" should be selected

    Examples:
      | TaskName |
      | KOL Identification, Mapping and Engagement |
      | Identification and Engagement with CoEs / Medical Institutions / Medical Societies / Professional Organisations |
      | Field Execution of Disease State Education and Awareness Activities |
      | Medical Information and Unsolicited Requests |
      | Evidence Generation Initiatives |


  @Skip
  Scenario Outline: Select and verify Patient Strategy tasks
    Given the user is on the Patient Strategy task page
    When the user selects the  Patient Strategy task "<TaskName>"
    Then the patient strategy tasks should be selected

    Examples:
      | TaskName                                           |
      | Patient Advocacy Group (PAG)                       |
      | Patient Advisory Board (PAB)                       |
      | Patient Finding Strategy, Mobilisation (Diagnostics) and Tracking|
      | Patient Service Programme (PSP)                    |
      | Named Patient Access |
      | Bridging Programmes  |


  @Skip
  Scenario Outline: Select and verify Forecasting tasks
    Given the user navigates to the Forecasting section
    When the user selects the forecasting tasks "<TaskName>"
    Then the forecasting tasks "<TaskName>" should be selected

    Examples:
      | TaskName       |
      | Market Sizing  |
      | Forecasting    |
      | Budgeting      |

  @Skip
  Scenario Outline: Select and verify Commercial Effectiveness task
    Given the user navigates to the Commercial Effectiveness section
    When the user selects the commercial effectiveness task "<TaskName>"
    Then the commercial effectiveness task "<TaskName>" should be selected

    Examples:
      | TaskName |
      | Segmentation and Targeting |
      | Sales Force Sizing and Structure |
      | Systems, Planning and Reporting |
      | Sales Force Preparation |
      | Internal Sales Force Engagement |
      | Integrated C&ME Plan |
      | Incentive Compensation Planning |
      | Commercial Launch |
      | Launch Metrics and KPIs for Brand Strategy and Messaging |
      | SFE Metrics |
      | Launch Metrics and KPIs for Market Access |
      | Launch Metrics and KPIs for Medical Team and MSL |
      | Launch Metrics and KPIs for Regulatory |
      | Launch Metrics and KPIs for Tech Ops |
      | Launch Metrics and KPIs for Patient Strategy, Associations and Services |

  @Skip
  Scenario: Select and verify HR & Admin task
    Given the user navigates to the HR & Admin section
  @Skip
  Scenario Outline: Select and verify Tech Ops task
    Given the user navigates to the Tech Ops section
    When the user selects the tech Ops task "<TaskName>"
    Then the tech Ops task "<TaskName>" should be selected

    Examples:
      | TaskName |
      | Timely Communication and Ongoing Validation of Business Case Assumptions |
      | Quality Assurance and Filing Support |
      | Confirm distribution model |
      | Ensure transport lane validation and appropriate licenses are in place for transport of stock within country |
      | Milestone: First pack available |
      | IPP Milestone: Supply Ready: Trade Stock Available |
      | Legal and Contracts |

  Scenario: Select niche product preparation tasks
    Given the user switches to the Niche view
    And the user navigates to the Product Preparation section
    When the user selects brand strategy localisation tasks
    And the user selects situational analysis and TPP related tasks
    And the user selects GLOCAL global positioning and messaging localisation
    And the user selects localisation of messaging and materials of GLOCAL
    And the user clicks on the Create Launch Plan button
    Then the launch plan should be created successfully

  Scenario: Verify selected launch plan tasks are displayed in the Task List
    Given the user has created a launch plan with selected tasks
    When the user navigates to the Task List page
    Then the selected tasks should be displayed in the task list
    And the user should be able to open each task


  Scenario: Verify Dashboard metrics and task list redirections
    Given the user is on the Dashboard page
    Then the total task count should be displayed correctly
    When the user clicks on the Total Tasks tile
    Then the user should be redirected to the Task List page showing all tasks
    Then the completed task count should be displayed correctly
    When the user clicks on the Completed Tasks tile
    Then the user should be redirected to the Task List page showing completed tasks
    Then the ongoing task count should be displayed correctly
    When the user clicks on the Ongoing Tasks tile
    Then the user should be redirected to the Task List page showing ongoing tasks
    Then the at risk task count should be displayed correctly
    When the user clicks on the At Risk Tasks tile
    Then the user should be redirected to the Task List page showing at risk tasks
    Then the delayed task count should be displayed correctly
    When the user clicks on the Delayed Tasks tile
    Then the user should be redirected to the Task List page showing delayed tasks
    And the section-wise functional task counts should match the selected tasks





