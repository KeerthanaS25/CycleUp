document.addEventListener("DOMContentLoaded", () => {
    const tableBody = document.querySelector("#bookingTable tbody");
    const agentId = 1; // Temporary placeholder until login is implemented

    // Load all open bookings
    fetch("/bookings/open")
        .then(response => response.json())
        .then(bookings => {
            tableBody.innerHTML = "";
            bookings.forEach(b => {
                const row = `
          <tr>
            <td>${b.id}</td>
            <td>${b.user.name}</td>
            <td>${b.address}</td>
            <td>${b.pickupDate}</td>
            <td>${b.pickupTime}</td>
            <td>${b.wasteType || "-"}</td>
            <td>${b.status}</td>
            <td>
              <button class="btn btn-success btn-sm" onclick="acceptBooking(${b.id})">Accept</button>
            </td>
          </tr>`;
                tableBody.insertAdjacentHTML("beforeend", row);
            });
        })
        .catch(err => console.error("Error loading bookings:", err));

    // Accept booking
    window.acceptBooking = (bookingId) => {
        fetch(`/bookings/${bookingId}/accept/${agentId}`, { method: "POST" })
            .then(response => {
                if (response.ok) {
                    alert("Booking accepted!");
                    location.reload();
                } else {
                    alert("Failed to accept booking");
                }
            })
            .catch(err => console.error("Error accepting booking:", err));
    };
});
