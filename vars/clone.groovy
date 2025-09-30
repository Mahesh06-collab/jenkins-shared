def call(string url, string branch){
  echo "This is cloning project"
  git url: "${url}", branch: "${branch}"
  echo "code is successfully cloned"
  }
