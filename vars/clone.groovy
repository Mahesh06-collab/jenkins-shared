def call(String url, String branch) {
    echo "Cloning repo: ${url}, branch: ${branch}"
    git url: url, branch: branch
}
