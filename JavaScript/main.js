console.log("Welcome to the Community Portal");

window.onload = function () {

    alert("Page loaded successfully");

    const savedEvent =
        localStorage.getItem("preferredEvent");

    if (savedEvent) {

        document.getElementById("eventType").value =
            savedEvent;
    }
};

const eventName = "Community Workshop";
const eventDate = "2026-06-15";
let seats = 50;

console.log(`${eventName} - ${eventDate}`);

function validatePhone() {

    const phone =
        document.getElementById("phone").value;

    if (phone !== "" && phone.length !== 10) {

        alert("Enter a valid 10 digit phone number");
    }
}

function displayFee() {

    const eventType =
        document.getElementById("eventType").value;

    const feeDisplay =
        document.getElementById("feeDisplay");

    if (eventType === "Music") {

        feeDisplay.innerHTML = "Fee : ₹500";
    }

    else if (eventType === "Sports") {

        feeDisplay.innerHTML = "Fee : ₹300";
    }

    else if (eventType === "Workshop") {

        feeDisplay.innerHTML = "Fee : ₹200";
    }

    else {

        feeDisplay.innerHTML = "";
    }
}

function showConfirmation() {

    document.getElementById("outputMessage").value =
        "Registration submitted successfully";
}

function countCharacters() {

    const count =
        document.getElementById("feedback").value.length;

    document.getElementById("charCount").innerHTML =
        count;
}

function enlargeImage(image) {

    if (image.style.width === "320px") {

        image.style.width = "220px";
        image.style.height = "150px";
    }

    else {

        image.style.width = "320px";
        image.style.height = "220px";
    }
}

function videoReady() {

    document.getElementById("videoMessage").innerHTML =
        "Video ready to play";
}

window.onbeforeunload = function () {

    return "Changes may not be saved";
};

function savePreference() {

    const eventType =
        document.getElementById("eventType").value;

    localStorage.setItem(
        "preferredEvent",
        eventType
    );

    sessionStorage.setItem(
        "currentEvent",
        eventType
    );

    alert("Preference saved");
}

function clearPreferences() {

    localStorage.clear();
    sessionStorage.clear();

    alert("Preferences cleared");
}

function findNearbyEvents() {

    if (!navigator.geolocation) {

        alert("Geolocation is not supported");
        return;
    }

    navigator.geolocation.getCurrentPosition(

        function (position) {

            document.getElementById("locationResult")
                .innerHTML =
                "Latitude : " +
                position.coords.latitude +
                "<br>Longitude : " +
                position.coords.longitude;
        },

        function (error) {

            if (error.code === error.PERMISSION_DENIED) {

                alert("Location permission denied");
            }

            else if (error.code === error.TIMEOUT) {

                alert("Request timed out");
            }

            else {

                alert("Unable to fetch location");
            }
        },

        {
            enableHighAccuracy: true,
            timeout: 5000
        }
    );
}

const events = [
    {
        name: "Music Festival",
        category: "Music",
        seats: 20
    },
    {
        name: "Sports Meet",
        category: "Sports",
        seats: 10
    },
    {
        name: "Workshop",
        category: "Workshop",
        seats: 15
    }
];

events.forEach(event => {

    if (event.seats > 0) {

        console.log(event.name);
    }
});

function addEvent(eventList, newEvent) {

    eventList.push(newEvent);
}

function registerUser() {

    try {

        if (seats <= 0) {

            throw new Error("No seats available");
        }

        seats--;

        console.log("Registration successful");
    }

    catch (error) {

        console.log(error.message);
    }
}

function filterEventsByCategory(category) {

    return events.filter(event =>
        event.category === category
    );
}

function registrationCounter() {

    let total = 0;

    return function () {

        total++;

        return total;
    };
}

const countRegistration =
    registrationCounter();

class Event {

    constructor(name, category, seats) {

        this.name = name;
        this.category = category;
        this.seats = seats;
    }
}

Event.prototype.checkAvailability =
    function () {

        return this.seats > 0;
    };

const sampleEvent =
    new Event("Music Festival", "Music", 20);

Object.entries(sampleEvent)
    .forEach(entry => console.log(entry));

const musicEvents =
    events.filter(event =>
        event.category === "Music"
    );

console.log(musicEvents);

const formattedEvents =
    events.map(event =>
        `Workshop on ${event.name}`
    );

console.log(formattedEvents);

document.addEventListener(
    "keydown",
    function () {

        console.log("Key pressed");
    }
);

fetch("https://jsonplaceholder.typicode.com/posts")
    .then(response => response.json())
    .then(data => console.log(data))
    .catch(error => console.log(error));

async function getEventsAsync() {

    try {

        const response =
            await fetch(
                "https://jsonplaceholder.typicode.com/posts"
            );

        const data =
            await response.json();

        console.log(data);
    }

    catch (error) {

        console.log(error);
    }
}

const { name, category } =
    sampleEvent;

console.log(name, category);

const copiedEvents = [...events];

const form =
    document.getElementById(
        "registrationForm"
    );

if (form) {

    form.addEventListener(
        "submit",
        function (event) {

            event.preventDefault();

            const userName =
                form.elements["name"].value;

            const email =
                form.elements["email"].value;

            if (
                userName === "" ||
                email === ""
            ) {

                alert(
                    "Please fill all fields"
                );

                return;
            }

            console.log(
                "Form submitted"
            );
        }
    );
}