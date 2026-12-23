.PHONY: help elasticsearch kibana logstash elasticsearch-kibana

help:
	@printf '%s\n' \
	  'Usage: make -C docker <target>' \
	  '' \
	  'Targets:' \
	  '  elasticsearch        Start Elasticsearch' \
	  '  kibana               Start Kibana (and Elasticsearch if needed)' \
	  '  logstash             Run the Logstash pipeline manually' \

elasticsearch:
	docker compose up -d elasticsearch

kibana:
	docker compose up -d kibana

logstash:
	docker compose run --rm logstash
