### Test Plan for Migrated Java Project
#### Unit Test Inventory
* `AndroidLauncher` class:
	+ `onCreate` method: assert uncaught exception handler is set correctly
	+ `PERMISSION_REQUEST_CODE` constant: assert value is 1
* `AndroidRhinoContext` class:
	+ `enter` method: assert context is prepared for Android
	+ `AndroidContextFactory` instance: assert it is created and set as global factory
* `Annotations` class:
	+ `Replace` annotation: assert it is applied to methods correctly
	+ `Final` annotation: assert it is applied to methods correctly
	+ `SyncField` annotation: assert it is applied to fields correctly
	+ `SyncLocal` annotation: assert it is applied to fields correctly
	+ `NoSync` annotation: assert it is applied to fields correctly

#### Automated Test Plan
* Integration tests:
	+ Test Android launcher integration with Rhino context
	+ Test annotation processing for entity interfaces
* API checks:
	+ Test Android API version compatibility
	+ Test Rhino API version compatibility
* Regression suite:
	+ Test existing functionality after migration
	+ Test for any regressions in annotation processing

#### Manual Test Cases
1. Launch Android application:
	* Steps: Install and launch the application on an Android device
	* Expected result: Application launches without errors
2. Test annotation processing:
	* Steps: Create a test class with annotated methods and fields, run the application
	* Expected result: Annotations are processed correctly and do not cause errors
3. Test Rhino context:
	* Steps: Create a test class that uses the Rhino context, run the application
	* Expected result: Rhino context is prepared and used correctly without errors

#### Version-Migration Focus
* Tests likely to break due to dependency/runtime version changes:
	+ Android API version compatibility tests
	+ Rhino API version compatibility tests
	+ Tests that rely on specific Java version features
	+ Tests that use deprecated or removed APIs
* Specific tests to focus on:
	+ `AndroidLauncher` class: `onCreate` method and uncaught exception handler
	+ `AndroidRhinoContext` class: `enter` method and `AndroidContextFactory` instance
	+ `Annotations` class: annotation processing for entity interfaces