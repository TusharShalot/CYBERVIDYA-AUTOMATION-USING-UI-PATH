const http = require("http");

let latestPayload = {
  lastUpdated: "Waiting for UiPath...",
  attendance: []
};

const server = http.createServer((req, res) => {
  if (req.url === "/api/attendance" && req.method === "POST") {
    let body = "";
    req.on("data", chunk => (body += chunk));
    req.on("end", () => {
      const time = new Date().toLocaleTimeString();
      latestPayload = {
        lastUpdated: time,
        attendance: JSON.parse(body)
      };
      console.log(`[${time}] Refreshed attendance received from UiPath!`);
      res.writeHead(200, { "Content-Type": "application/json" });
      res.end(JSON.stringify({ message: "Saved!", lastUpdated: time }));
    });
  } else if (req.url === "/api/attendance" && req.method === "GET") {
    res.writeHead(200, { "Content-Type": "application/json" });
    res.end(JSON.stringify(latestPayload));
  } else {
    res.writeHead(404, { "Content-Type": "application/json" });
    res.end(JSON.stringify({ error: "Use /api/attendance" }));
  }
});

server.listen(3000, () => {
  console.log("Server running at http://localhost:3000/api/attendance");
});