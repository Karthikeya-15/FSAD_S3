function analyze() {

    const fileInput = document.getElementById("file");
    const file = fileInput.files[0];

    // ✅ Check if file selected
    if (!file) {
        alert("Please upload a resume first");
        return;
    }

    const fd = new FormData();
    fd.append("file", file);

    // 🔹 Step 1: Upload Resume
    fetch("/uploadResume", {
        method: "POST",
        body: fd
    })
    .then(res => res.text())
    .then(uploadMsg => {
        console.log("Upload:", uploadMsg);

        // 🔹 Step 2: Extract Text
        const fd2 = new FormData();
        fd2.append("fileName", file.name);

        return fetch("/extractText", {
            method: "POST",
            body: fd2
        });
    })
    .then(res => res.text())
    .then(text => {

        console.log("Extracted Text:", text);

        // ❌ If extraction failed
        if (text.includes("Error")) {
            alert("Error extracting resume text");
            return;
        }

        // 🔹 Step 3: Analyze Resume
        const fd3 = new FormData();
        fd3.append("resumeText", text);

        return fetch("/analyzeResume", {
            method: "POST",
            body: fd3
        });
    })
    .then(res => {
        if (!res) return; // safety
        return res.text();
    })
    .then(data => {
        if (!data) return;

        // ✅ IMPORTANT (HTML rendering)
        document.getElementById("result").innerHTML = data;
    })
    .catch(err => {
        console.error("Error:", err);
        alert("Something went wrong!");
    });
}
document.getElementById("result").innerHTML = data;