const HF_API_KEY = process.env.HF_API_KEY;

async function generateInterviewReport({ resume, jobDescription, selfDescription }) {
  try {
    const prompt = `
You are an expert interviewer.

Return ONLY valid JSON.

Resume:
${resume}

Job Description:
${jobDescription}

Self Description:
${selfDescription}

Format:
{
  "technicalQuestions": [],
  "behaviourQuestions": [],
  "skillGaps": [],
  "summary": ""
}
`;

    const response = await fetch(
      "https://api-inference.huggingface.co/models/mistralai/Mistral-7B-Instruct-v0.2",
      {
        method: "POST",
        headers: {
          "Authorization": `Bearer ${HF_API_KEY}`,
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          inputs: prompt
        })
      }
    );

    const data = await response.json();

    console.log("RAW HF RESPONSE:", data);

    const text = data?.[0]?.generated_text || "";

    const start = text.indexOf("{");
    const end = text.lastIndexOf("}");

    if (start === -1 || end === -1) {
      throw new Error("Invalid JSON response");
    }

    return JSON.parse(text.slice(start, end + 1));

  } catch (error) {
    console.log("AI ERROR:", error.message);

    return {
      technicalQuestions: [],
      behaviourQuestions: [],
      skillGaps: [],
      summary: "AI temporarily unavailable"
    };
  }
}

module.exports = { generateInterviewReport };