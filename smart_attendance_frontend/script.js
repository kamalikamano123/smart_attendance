const BASE_URL = "http://localhost:8080";

// Student
function markAttendance() {
    const name = document.getElementById("studentName").value;
    const sessionId = document.getElementById("sessionId").value;

    fetch(`${BASE_URL}/attendance/mark?sessionId=${sessionId}&studentName=${name}`, {
        method: "POST"
    })
    .then(res => res.text())
    .then(data => {
        document.getElementById("markResult").innerText = data;
    });
}

function checkPercentage() {
    const name = document.getElementById("checkName").value;

    fetch(`${BASE_URL}/attendance/percentage?studentName=${name}`)
    .then(res => res.text())
    .then(data => {
        document.getElementById("percentageResult").innerText = data + "%";

        document.getElementById("progressBar").style.width = data + "%";

        if (data < 50) {
            document.getElementById("progressBar").style.background = "red";
        } else {
            document.getElementById("progressBar").style.background = "green";
        }
    });
}

// Admin
function createSession() {
    const subject = document.getElementById("subject").value;
    const date = document.getElementById("date").value;

    fetch(`${BASE_URL}/sessions/create?subject=${subject}&date=${date}`, {
        method: "POST"
    })
    .then(res => res.text())
    .then(alert);
}

function generateQR() {
    const id = document.getElementById("qrSessionId").value;
    document.getElementById("qrImage").src = `${BASE_URL}/sessions/qr/${id}`;
}

function exportAll() {
    window.open(`${BASE_URL}/attendance/export`, "_blank");
}

function exportBySubject() {
    const subject = document.getElementById("subjectName").value;
    window.open(`${BASE_URL}/attendance/export/${subject}`, "_blank");
}