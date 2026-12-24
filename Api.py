# =====================================================================
#  API TESTING FOR BEGINNERS  (requests + pytest)  -  every line explained
# =====================================================================
#  WHAT IS AN API?
#    An API is a web address (URL) that you send a request to, and it
#    sends back data (usually JSON). Example: ask for users -> get users.
#
#  WHAT IS API TESTING?
#    We send a request and then CHECK (assert) that the answer is what
#    we expected: right status code, right data, fast enough, etc.
#
#  HOW TO RUN:
#    Press the Run (play) button in VS Code, or in the terminal:
#        pytest Api.py -v -s
# =====================================================================


# ---------------------------------------------------------------
# IMPORTS  (bringing in tools that other people already wrote)
# ---------------------------------------------------------------
import requests      # lets Python send HTTP requests (GET, POST, PUT, DELETE...)
import jsonpath      # lets us pick values out of JSON using short "path" expressions
import pytest        # the testing framework: finds and runs our test functions


# ---------------------------------------------------------------
# 1. COMMON SETUP  (values we reuse in many tests)
# ---------------------------------------------------------------

# Your personal key, like a password that tells the server "it's me".
# Keep it private: don't post it on GitHub or share it publicly.
API_KEY = "free_user_ea2f0c8aa6b9d9a09acfc1f5a474cc06dd520af7a64478cd"

# The start of every URL. We write it once and add the rest in each test.
BASE_URL = "https://reqres.in/api"

# HEADERS = extra information sent WITH each request (like a letter's envelope).
HEADERS = {
    "x-api-key": API_KEY,                  # tells the server who we are (our key)
    "Content-Type": "application/json",    # tells the server we are sending JSON data
}

# Safety check: if someone forgets to put in a real key, stop immediately
# with a clear message instead of running 15 tests that will all fail.
if API_KEY == "PASTE_YOUR_REAL_KEY_HERE":
    raise SystemExit("Please paste your real API key into API_KEY at the top of the file.")


# ---------------------------------------------------------------
# 2. GET TESTS  (GET = "give me data", it does not change anything)
# ---------------------------------------------------------------

# pytest only runs functions whose names START with "test_".
def test_get_users_page_2():
    """GET a list of users and validate status, body and headers."""

    # f"..." is an f-string: {BASE_URL} gets replaced by its value.
    # Result: https://reqres.in/api/users?page=2   (?page=2 means "give me page 2")
    url = f"{BASE_URL}/users?page=2"

    # Send the GET request. The server's answer is stored in "response".
    response = requests.get(url, headers=HEADERS)

    # print() just shows information on screen so WE can see what happened.
    # "\n" at the start adds an empty line to keep the output readable.
    print("\nURL:", response.url)                                        # the final URL that was called
    print("Status code:", response.status_code)                          # number showing success/failure (200 = OK)
    print("Time taken:", response.elapsed.total_seconds(), "seconds")    # how long the server took to answer
    print("Content-Type:", response.headers.get("Content-Type"))         # what kind of data came back (JSON, HTML...)

    # assert = "this MUST be true, otherwise the test FAILS".
    # 200 means the request succeeded.
    assert response.status_code == 200

    # Convert the JSON text from the server into a Python dictionary,
    # so we can read values like data["page"].
    data = response.json()
    print("Page number:", data["page"])               # the "page" field in the response
    print("Users on this page:", len(data["data"]))   # len() = how many items are in the "data" list

    assert data["page"] == 2          # we asked for page 2, so the server must say page 2
    assert len(data["data"]) > 0      # the list of users must not be empty

    # JSONPath: a short way to dig into JSON.
    #   $          = the top of the JSON
    #   .data      = go into the "data" list
    #   [*]        = every item in that list
    #   .last_name = take the "last_name" of each item
    # Result: a Python list of all last names.
    last_names = jsonpath.jsonpath(data, "$.data[*].last_name")
    print("Last names:", last_names)
    assert last_names[0] == "Lawson"   # the first last name on page 2 should be Lawson

    # "in" checks if a piece of text is inside another text.
    # The header may look like "application/json; charset=utf-8", so we use "in".
    assert "application/json" in response.headers["Content-Type"]

    # Performance check: the server must answer in under 3 seconds.
    assert response.elapsed.total_seconds() < 3


def test_get_single_user():
    """GET one user by id and validate the fields inside 'data'."""

    # /users/2 means "give me only the user whose id is 2".
    response = requests.get(f"{BASE_URL}/users/2", headers=HEADERS)
    print("\nStatus code:", response.status_code)
    assert response.status_code == 200    # request must succeed

    # For a single user, the details are inside the "data" part of the JSON.
    user = response.json()["data"]
    print("User:", user["first_name"], user["last_name"], "|", user["email"])

    assert user["id"] == 2                # we asked for id 2, so we must get id 2
    assert user["first_name"] == "Janet"  # user 2 is Janet
    assert "@" in user["email"]           # a valid email always contains "@"


def test_get_user_not_found():
    """NEGATIVE test: a user that doesn't exist should give 404."""
    # A NEGATIVE test checks that the API behaves correctly when we do
    # something wrong. User 23 does not exist, so we expect an error.
    response = requests.get(f"{BASE_URL}/users/23", headers=HEADERS)
    print("\nStatus code:", response.status_code)
    print("Body:", response.json())

    assert response.status_code == 404    # 404 = "Not Found"
    assert response.json() == {}          # body should be an empty JSON object {}


def test_get_users_with_query_params():
    """Pass query parameters using params=."""
    # Instead of typing ?page=2&per_page=3 inside the URL by hand,
    # we give a dictionary to params= and requests builds the URL for us.
    response = requests.get(f"{BASE_URL}/users", params={"page": 2, "per_page": 3}, headers=HEADERS)
    print("\nFinal URL:", response.url)                 # shows the URL requests built
    print("Status code:", response.status_code)

    assert response.status_code == 200
    print("Users returned:", len(response.json()["data"]))
    assert len(response.json()["data"]) == 3            # we asked for 3 per page, so we need exactly 3


# ---------------------------------------------------------------
# 3. POST TEST  (POST = "create something new on the server")
# ---------------------------------------------------------------
def test_create_user():
    """POST sends data to the server to create a new resource."""

    # The data we want to send, written as a Python dictionary.
    payload = {"name": "John Doe", "job": "software engineer"}

    # json=payload converts the dictionary to JSON text and sends it in the request body.
    response = requests.post(f"{BASE_URL}/users", json=payload, headers=HEADERS)

    print("\nStatus code:", response.status_code)
    print("Response body:", response.json())

    assert response.status_code == 201      # 201 = "Created" (something new was made)

    body = response.json()
    assert body["name"] == "John Doe"               # server echoes back the name we sent
    assert body["job"] == "software engineer"       # ...and the job we sent
    assert "id" in body                             # server must give the new user an id
    assert "createdAt" in body                      # ...and the time it was created


# ---------------------------------------------------------------
# 4. PUT and PATCH TESTS  (both UPDATE existing data)
# ---------------------------------------------------------------
def test_update_user_put():
    """PUT replaces the WHOLE resource."""
    # PUT = send the complete new version of the user (all fields).
    payload = {"name": "John Doe", "job": "senior engineer"}
    response = requests.put(f"{BASE_URL}/users/2", json=payload, headers=HEADERS)

    print("\nStatus code:", response.status_code)
    print("Response body:", response.json())

    assert response.status_code == 200                       # 200 = update succeeded
    assert response.json()["job"] == "senior engineer"       # the job is now the new value
    assert "updatedAt" in response.json()                    # server adds the time of the update


def test_update_user_patch():
    """PATCH changes only SOME fields."""
    # PATCH = change only the fields we send (here only "job"), leave the rest.
    response = requests.patch(f"{BASE_URL}/users/2", json={"job": "team lead"}, headers=HEADERS)

    print("\nStatus code:", response.status_code)
    print("Response body:", response.json())

    assert response.status_code == 200
    assert response.json()["job"] == "team lead"             # job changed as requested


# ---------------------------------------------------------------
# 5. DELETE TEST  (DELETE = "remove something")
# ---------------------------------------------------------------
def test_delete_user():
    """DELETE removes the resource. Success returns 204 (No Content)."""
    response = requests.delete(f"{BASE_URL}/users/2", headers=HEADERS)

    print("\nStatus code:", response.status_code)
    print("Body is empty:", response.text == "")    # True/False: is the response text empty?

    assert response.status_code == 204   # 204 = "success, and there is nothing to send back"
    assert response.text == ""           # so the body must be empty


# ---------------------------------------------------------------
# 6. LOGIN TESTS  (one success case + one failure case)
# ---------------------------------------------------------------
def test_login_successful():
    # Test account that reqres provides for practice.
    payload = {"email": "eve.holt@reqres.in", "password": "cityslicka"}
    response = requests.post(f"{BASE_URL}/login", json=payload, headers=HEADERS)

    print("\nStatus code:", response.status_code)
    print("Response body:", response.json())

    assert response.status_code == 200          # login worked
    assert "token" in response.json()           # a token (like a ticket) proves we are logged in


def test_login_missing_password():
    """NEGATIVE test: missing password must give 400 (Bad Request)."""
    # We send ONLY the email, no password, on purpose.
    response = requests.post(f"{BASE_URL}/login", json={"email": "eve.holt@reqres.in"}, headers=HEADERS)

    print("\nStatus code:", response.status_code)
    print("Response body:", response.json())

    assert response.status_code == 400                        # 400 = "Bad Request" (our request was incomplete)
    assert response.json()["error"] == "Missing password"     # the error message should say what was wrong


# ---------------------------------------------------------------
# 7. PARAMETRIZED TEST  (one test function, many different inputs)
# ---------------------------------------------------------------

# This decorator tells pytest: run the function below once for EACH pair
# in the list. So this one function becomes 5 separate tests.
@pytest.mark.parametrize(
    "user_id, expected_status",                              # names of the two inputs
    [(1, 200), (2, 200), (12, 200), (23, 404), (9999, 404)], # each pair = (id to ask for, status we expect)
)
def test_get_user_by_id_parametrized(user_id, expected_status):
    # pytest fills user_id and expected_status automatically from the list above.
    response = requests.get(f"{BASE_URL}/users/{user_id}", headers=HEADERS)
    print(f"\nUser id {user_id} -> status {response.status_code} (expected {expected_status})")
    assert response.status_code == expected_status   # actual status must match the expected one


# ---------------------------------------------------------------
# 8. RUN BLOCK  (makes the VS Code play button work)
# ---------------------------------------------------------------

# This line is True only when you run THIS file directly
# (not when another file imports it).
if __name__ == "__main__":
    # Run pytest on this very file (__file__ = this file's name).
    #   -v = verbose: show the name of each test
    #   -s = show: print() output (pytest hides it otherwise)
    pytest.main([__file__, "-v", "-s"])