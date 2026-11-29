ASCII = lib/ascii-table-1.12.1.jar
JCOLOR = lib/JColor-5.5.1.jar

WordSearch.jar: bin/Main.class bin/WordList.class bin/GridMaker.class bin/GridSolver.class $(ASCII) $(JCOLOR)
	jar xf $(ASCII) com
	jar xf $(JCOLOR) com
	jar cfe WordSearch.jar Main com -C bin .
	rm -rf com

bin/%.class: src/%.java
	javac -cp $(ASCII):$(JCOLOR) -sourcepath src -d bin $<

run: WordSearch.jar
	java -jar WordSearch.jar

clean:
	rm -rf bin com WordSearch.jar