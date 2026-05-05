const boardElement = document.getElementById("board");
const messageElement = document.getElementById("message");
const statusElement = document.getElementById("status");

let currentState = null;

function createCell(index) {
    const button = document.createElement("button");
    button.className = "cell";
    button.type = "button";
    button.setAttribute("aria-label", `Cell ${index + 1}`);
    button.addEventListener("click", () => playMove(index));
    return button;
}

function renderBoard(state) {
    boardElement.innerHTML = "";

    state.board.forEach((mark, index) => {
        const cell = createCell(index);
        cell.textContent = mark;
        cell.disabled = Boolean(mark) || state.status !== "IN_PROGRESS";

        if (mark) {
            cell.classList.add(mark.toLowerCase());
        }

        boardElement.appendChild(cell);
    });
}

function renderState(state) {
    currentState = state;
    statusElement.textContent = state.status.replace("_", " ");
    messageElement.textContent = state.message;
    renderBoard(state);
}

async function loadStatus() {
    const response = await fetch("status");
    renderState(await response.json());
}

async function playMove(position) {
    const response = await fetch("play", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            player: currentState.currentPlayer,
            position
        })
    });

    const body = await response.json();

    if (!response.ok) {
        messageElement.textContent = body.error || "Unable to play move";
        return;
    }

    renderState(body);
}

loadStatus().catch(() => {
    statusElement.textContent = "ERROR";
    messageElement.textContent = "Unable to load game status.";
});
