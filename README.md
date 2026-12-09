Prerequisites



Eclipse:



Eclipse IDE for Java and DSL Developers,
Xtext, Xtend, EMF/Ecore Tools and Plug-in Development Environment (PDE). Install missing components using Help > Eclipse Marketplace or Install New Software.
Java 25



Graphviz diagrams:



Graphviz installed and its 'bin' directory on PATH: https://graphviz.org/download/



Emulator:



Python 3



Import



1. Extract the ZIP into a permanent directory, e.g. C:\\BESS\_DSL.
2. Start Eclipse using a new workspace outside the extracted directory.
3. Select File > Import > General > Existing Projects into Workspace.
4. Select the extracted repository as the root directory and import all seven Eclipse projects
5. Enable Project > Build Automatically



Rebuild the modelling language



1. Open BESS/model/bESS.genmodel in the EMF Generator editor.
2. Right-click the top-level model node and select Generate Model Code.
3. Find GenerateBESS.mwe2 in org.example.bess.dsl. Right-click it and select Run As > MWE2 Workflow.
4. Select Project > Clean and rebuild the projects.



DSL editor



1. Right-click org.example.bess.dsl and select Run As > Eclipse Application (or create an Eclipse Application launch configuration using the workspace plug-ins).
2. In the second Eclipse instance, import BESSConfigurations from the extracted repository using **Existing Projects into Workspace**. Leave Copy projects into workspace unchecked.
3. Open library/EquipmentLibrary.bess and examples/SmallAirCooled.bess. Verify that equipment type references resolve (Ctrl+click a type name).
4. Open and save an example configuration after making a small edit if necessary. The generated files should appear in generated summary text.



Running the Emulator



This will install streamlit pandas and graphviz packages



Open a terminal in the emulator folder, run

```cmd
python -m venv .venv
.venv\\\\Scripts\\\\activate
python -m pip install -r requirements.txt
python -m streamlit run app.py
```

Open the URL printed by Streamlit.
Upload a generated container JSON file from `BESSConfigurations/src-gen`

