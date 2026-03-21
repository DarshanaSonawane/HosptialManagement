const express = require("express");
const cookieParser = require("cookie-parser");
const cors=require('cors');
const app = express();

// Body parsers


app.use(cors({
  origin: "http://localhost:5173", // ✅ exact frontend URL
  credentials: true               // ✅ allow cookies
}));

app.use(express.json());
app.use(express.urlencoded({ extended: true }));

// Cookie parser
app.use(cookieParser());

// Routes
const authroutes = require("./routes/auth.routes");
const interviewRoutes=require("./routes/interview.routes");
app.use("/api/auth", authroutes);
app.use("/api/interview",interviewRoutes);

module.exports = app;