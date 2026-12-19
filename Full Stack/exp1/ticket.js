// online ticket booking system using asynchronous programming features like Callback, Promises, async/await.

/*Key Idea
    Callback → Passes a function to handle result after delay.
    Promise → Cleaner syntax with .then() and .catch().
    Async/Await → Most readable, looks synchronous but still asynchronous.
*/

// --- Using Callback ---
function bookTicketCallback(show, callback) {
    console.log(`Booking ticket for ${show}...`);
    setTimeout(() => {
        callback(null, `Ticket confirmed for ${show}`);
    }, 2000); // simulate delay
}

bookTicketCallback("Movie A", (err, result) => {
    if (err) console.error(err);
    else console.log(result);
});

// --- Using Promise ---
function bookTicketPromise(show) {
    console.log(`Booking ticket for ${show}...`);
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(`Ticket confirmed for ${show}`);
        }, 2000);
    });
}

bookTicketPromise("Movie B")
    .then(result => console.log(result))
    .catch(err => console.error(err));

// --- Using Async/Await ---
async function bookTicketAsync(show) {
    console.log(`Booking ticket for ${show}...`);
    const result = await new Promise((resolve) => {
        setTimeout(() => resolve(`Ticket confirmed for ${show}`), 2000);
    });
    console.log(result);
}

bookTicketAsync("Movie C");
