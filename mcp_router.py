import os
import sys
from mcp.server.fastmcp import FastMCP
from openai import OpenAI

# Initialize the MCP Server bridging to your local model
mcp = FastMCP("LM Studio Bridge")

# Initialize the client pointed to your local LM Studio instance
# The default port is 1234. Update the port below if yours is different.
client = OpenAI(
    base_url="http://127.0.0.1:1234/v1",
    api_key="lm-studio" # Dummy key for LM Studio
)

@mcp.tool()
def query_qwen_coder(prompt: str) -> str:
    """
    Sends a complex coding prompt to the locally running Qwen Coder 30B model through LM Studio.
    Use this whenever a task requires local offline inference or when requested by the user.
    """
    try:
        response = client.chat.completions.create(
            model="qwen/qwen3-coder-30b", # Specifically requested model name
            messages=[
                {"role": "system", "content": "You are a senior Kotlin/Android developer assistant."},
                {"role": "user", "content": prompt}
            ],
            temperature=0.2, # Low temperature for accurate coding
            stream=False
        )
        return response.choices[0].message.content
    except Exception as e:
         return f"Error: Could not connect to LM Studio. Make sure it is running and the local server is started on port 1234. Details: {e}"

if __name__ == "__main__":
    # Run the server via standard input/output
    mcp.run()
