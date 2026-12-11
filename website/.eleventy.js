
module.exports = function(eleventyConfig) {
	// Passthrough Files
	eleventyConfig.addPassthroughCopy("src/css");
	eleventyConfig.addPassthroughCopy("src/js");
	eleventyConfig.addPassthroughCopy("src/robots.txt");
	eleventyConfig.addPassthroughCopy("src/blog/posts/COPYRIGHT");
	eleventyConfig.addPassthroughCopy("src/media");
	eleventyConfig.addPassthroughCopy("src/favicon.ico");

	return {
		htmlTemplateEngine: "njk",
		markdownTemplateEngine: "njk",
		dir: {
			input: "src",
			output: "docs",
		},
	};
};
