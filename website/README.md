# Kà ìwé Project Website
This is the project website for the presentation submission of the COMP3350 Group Project. The site is currently available at [this link](https://kaiwe.dextersig.ca).

# Developer Information

## Build Instructions

1. Clone the repository and switch to the main branch.
2. Ensure `npm` is installed on your machine.
3. In the root directory (of the project, not your operating system), run `npm install` to install the eleventy static site generator, the RSS generation plugin, and any other required dependencies.
4. Use the command `npm run build` to build the site. Alternatively, use the command `npm start` to build the site and automatically host it on a local web server.

## Architecture Information
The site is powered by the [11ty](https://www.11ty.dev/) static site generator, which outputs valid HTML and CSS from Markdown content and Nunjucks template files. Running the build instructions above will read the contents of the `src` directory and output a valid website into the `docs` directory.

the `/src/_includes/` directory is where are the templates are held. These are either `.njk` template files or `.html` static website syntax. The `/src/`'s markdown files referene a page name, description, and template to borrow from to generate the page. All of the other files in the `/src/` directory are valid website files.
