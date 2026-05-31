document.querySelector("form")
.addEventListener("submit", function(event) {

    const to =
        document.querySelector(
            "input[name='to']"
        ).value;

    const subject =
        document.querySelector(
            "input[name='subject']"
        ).value;

    const body =
        document.querySelector(
            "textarea[name='body']"
        ).value;

    if(!to || !subject || !body){

        alert(
          "To, Subject and Body are mandatory."
        );

        event.preventDefault();
        return;
    }

    const button =
        document.querySelector("button");

    button.innerText = "Sending...";
    button.disabled = true;
});