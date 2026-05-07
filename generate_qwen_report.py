from openai import OpenAI

client = OpenAI(base_url='http://127.0.0.1:1234/v1', api_key='lm-studio')

prompt = """
Please write a brief technical report summarizing the operations we successfully completed to configure our IDE using the Model Context Protocol (MCP).
The steps included:
1. Installing the official 'mcp' and 'openai' python packages.
2. Creating a python file 'mcp_router.py' using mcp.server.fastmcp bridging to a local API.
3. Connecting the router script to LM Studio running on localhost:1234, specifically configured for the Qwen Coder 30B model.
4. Registering the python script inside the IDE's mcp_config.json file to finalize the bridge.
"""

print('Asking your local Qwen Coder to generate the report...\n')

try:
    r = client.chat.completions.create(
        model='qwen/qwen3-coder-30b',
        messages=[{'role': 'user', 'content': prompt}],
        temperature=0.4
    )
    
    print("="*60)
    print("               OFFICIAL QWEN CODER REPORT               ")
    print("="*60)
    print("\n" + r.choices[0].message.content)
    print("\n" + "="*60)
except Exception as e:
    print(f"Failed to connect to LM Studio! Check that the server is running on port 1234. Error: {e}")
