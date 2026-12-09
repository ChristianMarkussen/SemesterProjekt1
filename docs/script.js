fetch("data.json")
  .then((response) => response.json())
  .then((data) => {
    const msaList = document.querySelector("#msaContainer");

    let popoverID = 0;
    for (const msa of data.msas) {
      /*MSA BOX*/
      const msaContainer = document.createElement("button");
      msaContainer.classList.add("msaContainer");
      msaContainer.appendChild(document.createElement("h3")).textContent =
        msa.classType;
      msaContainer.appendChild(document.createElement("h2")).textContent =
        msa.title;

      const img = document.createElement("img");
      img.classList.add("favoriteImg");
      if (msa.favorite) {
        img.src = "pictures/starred.png";
      } else {
        img.src = "pictures/star-empty.png";
      }
      msaContainer.appendChild(img);

      //Opretter unorganized list med rating / længde
      const ul = document.createElement("ul");
      const rating = document.createElement("li");
      const time = document.createElement("li");

      rating.innerHTML += '<img src="pictures/rangeOrange.png" class="icon">'; //Tilføjer icon
      rating.innerHTML += "<p><strong>" + msa.rating + "</strong>/10</p>"; //Tilføjer rating nummer

      //Beregner længden af Movie ala - 1h 30m
      let hours = Math.floor(msa.runtime / 60);
      let minutes = msa.runtime % 60;
      let length = hours + "h " + minutes + "m";

      //Indsætter længden eller antal episoder
      if (msa.classType == "Movie") {
        time.innerHTML += '<img src="pictures/clockOrange.png" class="icon">';
        time.innerHTML += "<p>" + length + "</p>";
      } else {
        time.innerHTML += '<img src="pictures/tvOrange.png" class="icon">';
        let episodeAmount = 0;
        for (const season of msa.seasons) {
          episodeAmount += season.episodes;
        }
        time.innerHTML += "<p>" + episodeAmount + " episoder i alt</p>";
      }

      ul.appendChild(rating);
      ul.appendChild(time);
      msaContainer.appendChild(ul);

      //
      //
      //
      /*MSA DETAILS POPOVER */
      const msaDetails = document.createElement("dialog");
      msaDetails.classList.add("msaDetails");
      msaDetails.popover = "auto";
      msaDetails.id = "msaDetails" + popoverID;

      let watchStatus = "";
      if (msa.watchStatus == "hasWatched") {
        watchStatus = "Watched";
      } else if (msa.watchStatus == "wantToWatch") {
        watchStatus = "Want to Watch";
      } else {
        watchStatus = "No Status";
      }

      msaDetails.innerHTML +=
        "<h3>" + msa.classType + "</h3><h3>" + watchStatus + "</h3>"; //Sætter Movie & Watch Status
      msaDetails.appendChild(document.createElement("h2")).textContent =
        msa.title;

      /*RATING BAR*/
      let ratingBar =
        '<div class="ratingBar" role="img" aria-label="Rating ' +
        msa.rating +
        ' out of 10">';
      for (let i = 0; i < 10; i++) {
        if (i < msa.rating) {
          ratingBar += '<span class="filled"></span>';
        } else {
          ratingBar += "<span></span>";
        }
      }
      ratingBar += "</div>";

      /*RUNTIME ELLER EPISODER*/
      let lengthLabel = "";
      let lengthValue = "";
      if (msa.classType == "Movie") {
        lengthLabel = "Runtime";
        lengthValue = length; // bruger "length" fra linje 36, fx "2h 49m"
      } else {
        lengthLabel = "Episodes";
        let episodeTotal = 0;
        for (const season of msa.seasons) {
          episodeTotal += season.episodes;
        }
        lengthValue = episodeTotal + " episodes";
      }

      /*DETAIL BOKSE: Rating, Runtime/Episodes, Genre*/
      const detailBoxContainer = document.createElement("div");
      detailBoxContainer.classList.add("msa-detailer-container");
      detailBoxContainer.innerHTML =
        '<div class="msa-detailer-box">' +
        "<h4>Rating</h4>" +
        "<p><strong>" +
        msa.rating +
        "</strong>/10</p>" +
        ratingBar +
        "</div>" +
        '<div class="msa-detailer-box">' +
        "<h4>" +
        lengthLabel +
        "</h4>" +
        "<p><strong>" +
        lengthValue +
        "</strong></p>" +
        "</div>" +
        '<div class="msa-detailer-box">' +
        "<h4>Genre</h4>" +
        "<p><strong>" +
        msa.genres.join(", ").replaceAll("_", " ") +
        "</strong></p>" +
        "</div>";

      msaDetails.appendChild(detailBoxContainer);

      //Favorite
      const favorite = document.createElement("img");
      favorite.classList.add("favoriteImg");
      if (msa.favorite) {
        favorite.src = "pictures/starred.png";
      } else {
        favorite.src = "pictures/star-empty.png";
      }
      msaDetails.appendChild(favorite);

      /*DIRECTOR & CAST*/
      let directors = "";
      for (const director of msa.directors) {
        directors += director.name + ", ";
      }
      directors = directors.slice(0, -2); // Fjerner det sidste komma

      let directorLabel = "";
      if (msa.directors.length == 1) {
        directorLabel = "Director";
      } else {
        directorLabel = "Directors";
      }

      let castList = "";
      for (const actor of msa.actors) {
        let actorType = actor.actorType === "Actor" ? "Actor" : "Voice Actor"; //hvis actorType er Actor så "Actor ellers Voice Actor"
        castList +=
          '<span class="msa-detailer-actor">' +
          actor.name +
          " <small>" +
          actorType +
          "</small></span>";
      }

      const infoContainer = document.createElement("div");
      infoContainer.classList.add("msa-detailer-info");
      infoContainer.innerHTML =
        "<h4>" +
        directorLabel +
        "</h4>" +
        "<p>" +
        directors +
        "</p>" +
        "<h4>Cast</h4>" +
        '<div class="msa-detailer-cast">' +
        castList +
        "</div>";

      msaDetails.appendChild(infoContainer);

      /*DESCRIPTION & COMMENT*/
      let comment = "";
      if (msa.comment) {
        comment = msa.comment;
      } else {
        comment = "No comment yet";
      }

      let description = "";
      if (msa.description) {
        description = msa.description;
      } else {
        description = "No description yet";
      }

      const textContainer = document.createElement("div");
      textContainer.classList.add("msa-detailer-text");
      textContainer.innerHTML =
        '<div class="msa-detailer-description">' +
        "<h4>Description</h4>" +
        "<p>" +
        description +
        "</p>" +
        "</div>" +
        '<div class="msa-detailer-comment">' +
        "<h4>Comment</h4>" +
        "<p>" +
        comment +
        "</p>" +
        "</div>";

      //Alle ting som skal gøres hver runde, fx id++ (popoverID)
      msaDetails.appendChild(textContainer);
      msaDetails.innerHTML +=
        '<button class="msaDetailsButton" popovertarget="msaDetails' +
        popoverID +
        '" popovertargetaction="hide">Close</button>';
      msaContainer.popoverTargetElement = msaDetails;
      popoverID++;
      document.body.appendChild(msaDetails);

      msaList.appendChild(msaContainer);
    }
  })
  .catch((error) => console.error("Error fetching data:", error));

fetch("nav.html")
  .then((response) => response.text())
  .then((html) => {
    const container = document.querySelector("#navContainer");
    container.innerHTML = html;

    //Tjek currentpage
    const currentPage = decodeURIComponent(
      window.location.pathname.split("/").pop() || "index.html",
    );
    const links = container.querySelectorAll("nav a");

    //Tjekker om linket's filPath er magen til current, hvilket betyder current bliver tilgivet klassen "active"
    for (const link of links) {
      if (link.getAttribute("href") === currentPage) {
        link.classList.add("active");
      }
    }
  });

const footerHTML = `
  <footer>
  <div id="footerContainer">
  <section>
  <h2 id="footerTitle">Om projektet</h2>
<p>Vi er fire softwareingeniørstuderende fra VIA UC Horsens, der sammen arbejder på et projekt, hvor vi bruger det, vi har lært på studiet indtil videre.</p>  </section>
  <section>
  <h2 id="footerTitle">Navigation</h2>
  <ul>
    <li><a href="index.html">Forside</a></li>
    <li><a href="domaenet.html">Om domænet</a></li>
    <li><a href="oversigt.html">Indhold</a></li>
    <li><a href="vejledning.html">Brugervejledning</a></li>
    <li><a href="kontakt.html">Kontakt</a></li>
    </ul>
  </section>
  </div>
  <p id="copyRight">&copy; 2026 | Lucas, Christian, Alex, Martin | Semesterprojekt, VIA UC Horsens</p>
  </footer>
  `;

document.body.insertAdjacentHTML("beforeend", footerHTML);

const currentPage = decodeURIComponent(
  window.location.pathname.split("/").pop() || "index.html",
);
const links = document.querySelectorAll("footer a");

for (const link of links) {
  if (link.getAttribute("href") === currentPage) {
    link.classList.add("active");
  }
}
