const mongoose = require('mongoose');

// Technical Questions
const technicalQuestionSchema = new mongoose.Schema({
  question: {
    type: String,
    required: [true, "Question is required"]
  },
  answer: {
    type: String,
    required: [true, "Answer is required"]
  },
  intention: {
    type: String,
    required: [true, "Intention is required"]
  }
}, { _id: false });

// Behaviour Questions
const behaviourQuestionSchema = new mongoose.Schema({
  question: {
    type: String,
    required: [true, "Question is required"]
  },
  answer: {
    type: String,
    required: [true, "Answer is required"]
  },
  intention: {
    type: String,
    required: [true, "Intention is required"]
  }
}, { _id: false });

// Skill Gap
const skillGapSchema = new mongoose.Schema({
  skill: {
    type: String,
    required: [true, "Skill is required"]
  },
  severity: {
    type: String,
    enum: ["low", "medium", "high"],
    required: [true, "Severity is required"]
  }
}, { _id: false });

// Preparation Plan
const preparationPlanSchema = new mongoose.Schema({
  day: {
    type: Number,
    required: [true, "Day is required"]
  },
  focus: {
    type: String,
    required: [true, "Focus is required"]
  },
  tasks: [{
    type: String,
    required: [true, "Task is required"]
  }]
}, { _id: false });

// Main Schema
const interviewReportSchema = new mongoose.Schema({
  jobDescription: {
    type: String,
    required: [true, "Job description is required"]
  },
  resume: {
    type: String
  },
  selfDescription: {
    type: String,
    required: [true, "Self description is required"]
  },
  matchScore: {
    type: Number,
    min: 0,
    max: 100
  },

  technicalQuestions: [technicalQuestionSchema],
  behaviourQuestions: [behaviourQuestionSchema],
  skillGaps: [skillGapSchema],
  preparationPlan: [preparationPlanSchema],
  user:{
    type:mongoose.Schema.Types.ObjectId,
    ref:"User",
    required:true
  }
});



const InterviewReport = mongoose.model("InterviewReport", interviewReportSchema);

module.exports = InterviewReport;