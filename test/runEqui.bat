rem runEqui.bat
java  -jar ..\dist\FSManager.jar c:\FSManager\test\Equi001.DAT c:\FSManager\test\Equi002.DAT
rem java  -jar ..\dist\FSManager.jar -nogui c:\FSManager\test\Equi001.DAT c:\FSManager\test\Equi002.DAT
rem java  -jar ..\dist\FSManager.jar c:\FSManager\test\Equi001.DAT c:\FSManager\test\Equi002.DAT -equi:tab
rem java  -jar ..\dist\FSManager.jar -nogui c:\FSManager\test\Equi001.DAT c:\FSManager\test\Equi002.DAT -equi:xml -settings c:\_STUDY\ECOLE_POLITECH\C_programming\FigureManager\test\Settings.xml
rem java  -jar ..\dist\FSManager.jar -nogui c:\FSManager\test\Equi001.DAT c:\FSManager\test\Equi002.DAT -equi:tab -equi:factsage c:\FactSage70 -filepath c:\FSManager\test
rem java  -jar ..\dist\FSManager.jar -nogui Equi001.DAT Equi002.DAT -equi:tab -equi:factsage c:\FactSage70 -filepath c:\FSManager\test\subdir
rem java  -jar ..\dist\FSManager.jar -nogui Equi001.DAT Equi002.DAT -equi:tab -equi:factsage c:\FactSage70 -filepath c:\FSManager\test\subdir -filepath c:\FSManager\test
rem java  -jar ..\dist\FSManager.jar -nogui Equi001.DAT Equi002.DAT -equi:xml -equi:factsage c:\FactSage70 -filepath c:\FSManager\test\subdir;c:\FSManager\test;
rem java  -jar ..\dist\FSManager.jar Equi001.DAT Equi002.DAT -equi:xml -equi:factsage c:\FactSage70 -filepath c:\FSManager\test\subdir;c:\FSManager\test; -equi:macro EquiMacro.txt
rem java  -jar ..\dist\FSManager.jar Equi001.DAT Equi002.DAT -equi:xml -equi:factsage c:\FactSage70 -filepath c:\FSManager\test\subdir;c:\FSManager\test; -equi:macro
rem java  -jar ..\dist\FSManager.jar Equi001.DAT Equi002.DAT -equi:xml -equi:factsage c:\FactSage70 -filepath c:\FSManager\test\subdir;c:\FSManager\test; -equi:macro -equi:bat equibat.txt -equi:bat equibat2.txt
rem java  -jar ..\dist\FSManager.jar -nogui Equi001.DAT Equi002.DAT subdir\Equi001.DAT subdir\Equi002.DAT -equi:xml -equi:factsage c:\FactSage70 -filepath c:\FSManager\test; -equi:macro -equi:bat equibat.txt -equi:bat equibat2.txt -equi:outpath equiout
rem java  -jar ..\dist\FSManager.jar -nogui Equi001.DAT Equi002.DAT subdir\Equi001.DAT subdir\Equi002.DAT -equi:xml -equi:factsage c:\FactSage70 -filepath c:\FSManager\test; -equi:macro -equi:bat equibat.txt -equi:bat equibat2.txt -equi:outpath equiout -equi:outnames EquiNames.txt