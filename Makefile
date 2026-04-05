compile:
	@if not exist bin mkdir bin
	javac -d bin src/*.java

test_01:
	java -cp bin src.MainDrive

clean:
	@if exist bin rd /s /q bin