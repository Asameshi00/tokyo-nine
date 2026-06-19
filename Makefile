# makefile

.PHONY: help
help:
	@echo "使用可能なコマンド"
	@echo "version : javaのバージョン確認"
	@echo "run : ゲーム起動"
	@echo "clean : buildファイルの削除"

.PHONY: version
version:
	java -version

.PHONY: run
run:
	mvn javafx:run

.PHONY: clean
clean:
	rm -rf target/*
