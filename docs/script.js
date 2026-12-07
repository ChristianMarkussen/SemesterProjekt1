fetch("data.json")
  .then((response) => response.json())
  .then((data) => {
    const msaList = document.querySelector("#user-table");

    for (const msa of data.msas) {
      const tr = document.createElement("tr");

      tr.appendChild(document.createElement("td")).textContent = msa.title;
      tr.appendChild(document.createElement("td")).textContent = msa.rating;
      tr.appendChild(document.createElement("td")).textContent = msa.classType;

      tr.appendChild(document.createElement("td")).textContent = msa.favorite;

      //Directors
      let directors = "";
      for (const director of msa.directors) {
        directors += director.name + ", ";
      }
      directors = directors.slice(0, -2); // Tager alt fra 0 -> -2, som er alt fra start til anden sidste, hvilket tager alt optil sidste komma
      tr.appendChild(document.createElement("td")).textContent = directors;

      //Genres
      tr.appendChild(document.createElement("td")).textContent =
        msa.genres.join(", ");

      // Actors
      let actors = "";
      for (const actor of msa.actors) {
        actorType = actor.actorType === "Actor" ? "Actor" : "Voice Actor"; //hvis actorType er Actor så "Actor ellers Voice Actor"

        actors += actor.name + ", " + actorType + " - ";
      }
      actors = actors.slice(0, -2); // Tager alt fra 0 -> -2, som er alt fra start til anden sidste, hvilket tager alt optil sidste komma
      tr.appendChild(document.createElement("td")).textContent = actors;

      //Watch Status
      if (msa.watchStatus === "hasWatched") {
        tr.appendChild(document.createElement("td")).textContent = "Watched";
      } else if (msa.watchStatus === "wantToWatch") {
        tr.appendChild(document.createElement("td")).textContent =
          "Want to Watch";
      } else {
        tr.appendChild(document.createElement("td")).textContent = "No Status";
      }

      //Length
      if (msa.runtime == null) {
        if (msa.seasons.length == 1) {
          tr.appendChild(document.createElement("td")).textContent =
            msa.seasons.length + " Season";
        } else {
          tr.appendChild(document.createElement("td")).textContent =
            msa.seasons.length + " Seasons";
        }
      } else {
        let hours = Math.floor(msa.runtime / 60);
        let minutes = msa.runtime % 60;
        let length = hours + "h " + minutes + "m";
        tr.appendChild(document.createElement("td")).textContent = length;
      }

      msaList.appendChild(tr);
    }
  })

  .catch((error) => console.error("Error fetching data:", error));

fetch("nav.html")
  .then((response) => response.text())
  .then((html) => {
    const container = document.querySelector("#navContainer");
    container.innerHTML = html;

    //Tjek currentpage
    const currentPage = window.location.pathname.split("/").pop();

    const links = container.querySelectorAll("nav a");

    //Tjekker om linket's filPath er magen til current, hvilket betyder current bliver tilgivet klassen "active" aka underline
    for (const link of links) {
      if (link.getAttribute("href") === currentPage) {
        link.classList.add("active");
      }
    }
  });
