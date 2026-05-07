import os
import docx
from docx import Document
from docx.shared import Pt, Inches, RGBColor
from docx.enum.text import WD_ALIGN_PARAGRAPH

# Directory where the AI saved all the markdown artifacts
ARTIFACT_DIR = r"C:\Users\deepx\.gemini\antigravity\brain\d6983db7-caef-468f-9951-7b907da971c7"

# Chronological order of compilation for 75-page density
FILES_IN_ORDER = [
    "ANTIGRAVITY_REPORT_FRONT_MATTER.md",
    "ANTIGRAVITY_REPORT_ACKNOWLEDGEMENTS.md", # Added Acknowledgement page
    "ANTIGRAVITY_REPORT_FRONT_AND_BACK.md", # Contains TOC
    "ANTIGRAVITY_REPORT_CH2_CH3.md",
    "ANTIGRAVITY_REPORT_CH4_CH5.md",
    "ANTIGRAVITY_REPORT_ASSEMBLY.md", # Narrative bridges
    "ANTIGRAVITY_REPORT_CH7.md",
    "ANTIGRAVITY_REPORT_CH8.md",
    "ANTIGRAVITY_REPORT_CH9_CH10.md"
]

def setup_style(doc):
    """Replicates the SAMS SRS Format: Times New Roman, 12pt, 1.5 Spacing, Justified"""
    style = doc.styles['Normal']
    font = style.font
    font.name = 'Times New Roman'
    font.size = Pt(12)
    style.paragraph_format.line_spacing = 1.5
    style.paragraph_format.alignment = WD_ALIGN_PARAGRAPH.JUSTIFY

def set_margins(section):
    """Academic Margins for SAMS Format Binding"""
    section.left_margin = Inches(1.5)
    section.right_margin = Inches(1.0)
    section.top_margin = Inches(1.0)
    section.bottom_margin = Inches(1.0)

def process_markdown_file(doc, filepath):
    if not os.path.exists(filepath):
        print(f"[ERROR] Cannot find {filepath}")
        return
    
    with open(filepath, 'r', encoding='utf-8') as f:
        lines = f.readlines()
        
    in_code_block = False
    code_content = []
    
    for line in lines:
        line = line.strip()
        if not line:
            doc.add_paragraph() # Add space organically
            continue
            
        # Handle Mermaid.js / Node.js Code Blocks
        if line.startswith("```"):
            in_code_block = not in_code_block
            if not in_code_block and len(code_content) > 0:
                p = doc.add_paragraph('\n'.join(code_content))
                p.style = doc.styles['Normal']
                p.paragraph_format.left_indent = Inches(0.5)
                # Apply monospace formatting to code blocks for visual clarity
                for run in p.runs:
                    run.font.name = 'Courier New'
                    run.font.size = Pt(10)
                code_content = []
            continue
            
        if in_code_block:
            code_content.append(line)
            continue
            
        # Parse Markdown Headers
        if line.startswith("### "):
            p = doc.add_paragraph(line[4:])
            p.style = doc.styles['Heading 3']
            p.runs[0].font.name = 'Times New Roman'
        elif line.startswith("## "):
            p = doc.add_paragraph(line[3:])
            p.style = doc.styles['Heading 2']
            p.runs[0].bold = True
            p.runs[0].font.name = 'Times New Roman'
        elif line.startswith("# "):
            p = doc.add_paragraph(line[2:])
            p.style = doc.styles['Heading 1']
            p.alignment = WD_ALIGN_PARAGRAPH.CENTER
            p.runs[0].bold = True
            p.runs[0].font.name = 'Times New Roman'
            
        # Parse Placeholders (Figma Screen Prompts & Figure Placeholders)
        elif "PLACEHOLDER" in line or "[INSERT" in line.upper():
            p = doc.add_paragraph(line)
            p.alignment = WD_ALIGN_PARAGRAPH.CENTER
            try:
                p.runs[0].bold = True
                p.runs[0].font.color.rgb = RGBColor(200, 0, 0) # Highlight placeholders in RED
            except:
                pass
                
        # Parse Table Rows manually (to keep textual data intact)
        elif line.startswith("|") and "---" in line:
            continue
        elif line.startswith("|"):
            clean_row = line.replace("**", "").replace("|", "  |  ")
            p = doc.add_paragraph(clean_row)
            p.style = doc.styles['Normal']
            
        # Standard Academic Paragraph execution
        else:
            # Strip excessive bold/italic markdown characters for clean compilation
            clean_line = line.replace("**", "").replace("_", "")
            p = doc.add_paragraph(clean_line)
            p.style = doc.styles['Normal']

def main():
    doc = Document()
    setup_style(doc)
    print("Initializing Unified Document Compilation Engine...")
    
    # Configure Academic Page Margins
    for section in doc.sections:
        set_margins(section)
        
    for filename in FILES_IN_ORDER:
        fullpath = os.path.join(ARTIFACT_DIR, filename)
        print(f"Ingesting Core Module: {filename}")
        process_markdown_file(doc, fullpath)
        doc.add_page_break()
        
    save_path = r"d:\Application\Antigravity data\ARTsFellow Android app\Final_Unified_Report.docx"
    doc.save(save_path)
    print("===================================================")
    print(f"SUCCESS! Output Generated at:\n{save_path}")
    print("===================================================")

if __name__ == '__main__':
    main()
