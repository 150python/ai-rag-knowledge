curl http://8.130.37.14:11434/api/generate \
  -H "Content-Type: application/json" \
  -d '{
        "model": "deepseek-r1:1.5b",
        "prompt": "1+1",
        "stream": false,
        "options": {
            "num_ctx": 512,
            "num_batch": 32
          }
      }'
