"""
=====================================================================
 PYTEST - ONE FILE, VERY EASY, EVERY TOPIC EXPLAINED
=====================================================================

HOW TO RUN (in the folder where this file is)
    pip install pytest
    pytest test_pytest_learning.py -v          see every test name
    pytest test_pytest_learning.py -v -s       also show print() lines

HOW THIS FILE IS ORGANISED
    - NO CLASSES. Only plain functions. Easy to read from top to bottom.
    - Each SECTION has:  WHAT / WHY / HOW  ->  code  ->  comments  ->  summary
    - Read one section, run the file, change something, run again.

THE ONE RULE THAT MATTERS MOST
    pytest only runs functions whose name starts with   test_
    If you name a function  check_login()  pytest silently IGNORES it.
"""


# =====================================================================
# SECTION 0: THE IMPORTS  (what each line at the top means)
# =====================================================================
# WHAT: "import" = bring in code that someone else wrote, so we can use it.
#
# There are two kinds:
#   1. STANDARD LIBRARY  = comes with Python, nothing to install.
#   2. THIRD-PARTY       = you installed it with pip (here: pytest).

import json          # STANDARD. Converts text <-> Python data (dicts, lists).
                     #           Used in the "data from a file" test.

import logging       # STANDARD. Writes log messages (like System.out but with levels).
                     #           Used in the caplog section.

import os            # STANDARD. Talks to the operating system.
                     #           Used for environment variables and os.getcwd().

import sys           # STANDARD. Gives system info, e.g. sys.platform ("win32" = Windows).
                     #           Used in the markers section.

import warnings      # STANDARD. Lets code issue "deprecated" warnings.
                     #           Used in the pytest.warns section.

from unittest.mock import Mock, patch
                     # STANDARD. Mock = a fake object we control.
                     #           patch = temporarily replace something by name.
                     #           Used in the mocking section.

import pytest        # THIRD-PARTY (pip install pytest). The testing library itself.
                     #           Gives us: @pytest.fixture, @pytest.mark, pytest.raises,
                     #           pytest.approx, pytest.param, pytest.skip, pytest.fail.


# =====================================================================
# SECTION 1: THE CODE WE WILL TEST  (plain functions, no classes)
# =====================================================================
# WHAT: tests check REAL code. Here we write some small functions to test.
# In a real project these would live in another file (for example
# calculator.py) and we would write   from calculator import add.
# To keep ONE file, we put them here.

def add(a, b):
    """Return the sum of a and b."""
    return a + b


def multiply(a, b):
    """Return a times b."""
    return a * b


def divide(a, b):
    """Return a divided by b. Dividing by zero is not allowed."""
    if b == 0:
        raise ZeroDivisionError("Cannot divide by zero")
    return a / b


def is_even(n):
    """True if n is even. % gives the remainder after dividing."""
    return n % 2 == 0


def get_grade(marks):
    """Turn marks (0 to 100) into a grade letter."""
    if marks < 0 or marks > 100:
        raise ValueError("Marks must be between 0 and 100")
    if marks >= 90:
        return "A"
    if marks >= 75:
        return "B"
    if marks >= 50:
        return "C"
    return "F"


def deposit(balance, amount):
    """Add money. Returns the NEW balance. Amount must be positive."""
    if amount <= 0:
        raise ValueError("Deposit must be positive")
    return balance + amount


def withdraw(balance, amount):
    """Take money out. Returns the NEW balance. Not allowed to go below 0."""
    if amount > balance:
        raise ValueError("Not enough money")
    return balance - amount


def push(stack, item):
    """Put an item on top of the stack (a list)."""
    stack.append(item)


def pop(stack):
    """Take the top item off the stack (last in, first out)."""
    if not stack:
        raise IndexError("pop from empty stack")
    return stack.pop()


def is_valid_password(pw):
    """Valid if: at least 8 characters, has a digit, has an uppercase letter."""
    if not isinstance(pw, str):
        return False
    return len(pw) >= 8 and any(c.isdigit() for c in pw) and any(c.isupper() for c in pw)


def is_palindrome(text):
    """True if the text reads the same backwards (ignores spaces, case, punctuation)."""
    cleaned = "".join(ch.lower() for ch in text if ch.isalnum())
    return cleaned == cleaned[::-1]          # [::-1] means "reversed"


def fizzbuzz(n):
    """Classic interview question."""
    if n % 15 == 0:
        return "FizzBuzz"
    if n % 3 == 0:
        return "Fizz"
    if n % 5 == 0:
        return "Buzz"
    return str(n)


def get_user_name(api, user_id):
    """Asks an 'api' object for a user. Real life: api talks to the internet."""
    response = api.get(f"/users/{user_id}")
    if response["status"] != 200:
        return None
    return response["name"]


# =====================================================================
# SECTION 2: YOUR FIRST TEST  (just assert)
# =====================================================================
# WHAT: a test is a function named  test_something().
# HOW : 1. call the code   2. write  assert <something that must be True>
#       assert True  -> test PASSES
#       assert False -> test FAILS
# No fixture, no marker. Only a function and assert.

def test_add_gives_five():
    result = add(2, 3)        # step 1: call the code
    assert result == 5        # step 2: check the answer


def test_is_even_checks():
    assert is_even(4)         # True  -> passes
    assert not is_even(7)     # "not" flips False into True -> passes


# More assert styles. All plain Python, no special words.
def test_more_assert_styles():
    assert 5 > 3                           # comparison
    assert "hello" in "hello world"        # text inside text
    assert 3 in [1, 2, 3]                  # item inside a list
    assert [1, 2] == [1, 2]                # lists: same items, same order
    assert "abc".upper() == "ABC"          # result of a method call
    assert add(1, 1) == 2, "1 + 1 should be 2"   # this message shows ONLY on failure


# Decimal numbers: never compare them with ==. Use pytest.approx.
# 0.1 + 0.2 is really 0.30000000000000004 in Python (and in Java).
def test_decimals_with_approx():
    assert 0.1 + 0.2 == pytest.approx(0.3)


# SUMMARY SECTION 2
#   test_ name + assert.  Decimals: pytest.approx.


# =====================================================================
# SECTION 3: TESTING THAT AN ERROR HAPPENS  (pytest.raises)
# =====================================================================
# WHAT: sometimes the CORRECT result is an error. Dividing by zero should fail.
# HOW : with pytest.raises(ErrorName):
#           code that should throw that error
# Meaning: "I EXPECT this error. If it does NOT happen, the test FAILS."
# (Java equivalent: assertThrows)

def test_divide_normal_result():
    assert divide(10, 2) == 5


def test_divide_by_zero_raises_error():
    with pytest.raises(ZeroDivisionError):
        divide(10, 0)                       # this line throws the error (good!)


def test_error_message_matches():
    # match= checks the TEXT of the error message (it is a pattern)
    with pytest.raises(ZeroDivisionError, match="Cannot divide"):
        divide(10, 0)


def test_error_object_can_be_inspected():
    # "as info" gives you the error object so you can look inside it
    with pytest.raises(ZeroDivisionError) as info:
        divide(1, 0)
    assert "zero" in str(info.value)        # info.value = the error itself


def test_withdraw_too_much_is_refused():
    with pytest.raises(ValueError, match="Not enough money"):
        withdraw(100, 500)


# SUMMARY SECTION 3
#   with pytest.raises(Error):  ...     match="text" checks the message.


# =====================================================================
# SECTION 4: FIXTURES, PART 1  (the problem and the solution)
# =====================================================================
# WHAT: a FIXTURE is a function that PREPARES something for tests.
#       Example: a new empty shopping cart.
# WHY : without fixtures you copy the same setup lines into every test.
# HOW : 1. put  @pytest.fixture  above a function
#       2. the function RETURNS the thing the tests need
#       3. a test asks for it by writing the fixture NAME as a parameter
#       4. pytest runs the fixture and gives you the result.
#          You never call the fixture yourself!
#
# The @pytest.fixture line is called a DECORATOR. It is a label that tells
# pytest "this function is a fixture".

# --- STEP A: WITHOUT a fixture. The same setup is repeated. ---
def test_cart_without_fixture_1():
    cart = []                       # setup repeated here...
    cart.append("apple")
    assert len(cart) == 1


def test_cart_without_fixture_2():
    cart = []                       # ...and repeated again here
    assert len(cart) == 0


# --- STEP B: WITH a fixture. The setup is written ONCE. ---
@pytest.fixture
def empty_cart():
    """Gives EVERY test that asks for it a brand-new empty list."""
    return []


# Look at the parameter name  empty_cart.
# It is NOT a variable we made. pytest sees the name, finds the fixture
# with the SAME name, runs it, and passes the returned list in.
def test_cart_with_fixture_1(empty_cart):
    empty_cart.append("apple")
    assert len(empty_cart) == 1


def test_cart_with_fixture_2(empty_cart):
    # A NEW empty list again, not the one from the test above.
    assert len(empty_cart) == 0


# SUMMARY SECTION 4
#   @pytest.fixture above a function that returns something.
#   Put the fixture NAME as a parameter of the test. pytest does the rest.
#   By default every test gets a NEW copy of the fixture result.


# =====================================================================
# SECTION 5: FIXTURES, PART 2  (setup AND cleanup with yield)
# =====================================================================
# WHAT: sometimes a fixture must CLEAN UP after the test.
#       Example: open a database, then close it.
# HOW : use  yield  instead of  return
#
#   code BEFORE yield  = SETUP    (runs before the test)
#   yield value        = the test runs NOW, and gets the value
#   code AFTER yield   = CLEANUP  (runs after the test, even if it FAILED)
#
# Think of yield as "pause here, let the test run, then continue".
# (Java equivalent: @BeforeEach and @AfterEach in one place.)
#
# TRY IT:  pytest test_pytest_learning.py -v -s -k database
#          (-s shows the print lines, so you SEE setup and cleanup)

@pytest.fixture
def database():
    print("\n[SETUP]   open the database")
    db = {"open": True, "users": []}      # a dict pretending to be a database
    yield db                              # <- the test runs HERE
    print("\n[CLEANUP] close the database")
    db["open"] = False                    # <- runs AFTER the test


def test_add_user_to_database(database):
    database["users"].append("Rae")
    assert "Rae" in database["users"]
    assert database["open"] is True


def test_database_starts_empty(database):
    # A fresh database again. The user from the test above is gone.
    assert database["users"] == []


# SUMMARY SECTION 5
#   return = setup only.   yield = setup, then the test, then cleanup.


# =====================================================================
# SECTION 6: FIXTURE SCOPE  (how often is the fixture built?)
# =====================================================================
# WHAT: "scope" = how long one fixture result lives.
#
#   scope="function"  (DEFAULT) built again for EVERY test     (safe)
#   scope="class"     built once per test class                 (not used here)
#   scope="module"    built ONCE for the whole file             (fast, shared)
#   scope="session"   built ONCE for the whole test run         (fastest, shared)
#
# WHY use a bigger scope? Expensive things (starting a browser, logging in)
# should happen once, not before every single test.
# DANGER: with a big scope, tests SHARE the same object. One test can change
# it and break the next test. Use big scope only for things tests do not change.

@pytest.fixture                     # default scope = "function"
def fresh_list():
    return []


def test_fresh_list_1(fresh_list):
    fresh_list.append("x")
    assert len(fresh_list) == 1


def test_fresh_list_2(fresh_list):
    fresh_list.append("y")
    assert len(fresh_list) == 1     # still 1: this is a NEW empty list


@pytest.fixture(scope="module")     # built ONCE for this whole file
def shared_list():
    print("\n[MODULE SCOPE] built only once")
    return []


def test_shared_list_1(shared_list):
    shared_list.append("hello")     # changes the shared list
    assert "hello" in shared_list


def test_shared_list_2(shared_list):
    # This only passes because test_shared_list_1 ran first and changed the list.
    # That is the DANGER: this test depends on the previous test. Bad habit!
    assert "hello" in shared_list


# SUMMARY SECTION 6
#   function (default) = fresh for each test.  module/session = built once, shared.


# =====================================================================
# SECTION 7: A FIXTURE THAT USES ANOTHER FIXTURE  +  autouse
# =====================================================================
# WHAT: a fixture can ask for another fixture, exactly like a test does.
# HOW : list the other fixture's name as a parameter of the fixture.
# pytest builds the chain in the right order automatically.

@pytest.fixture
def user_list():                     # step 1: a plain list of users
    return []


@pytest.fixture
def logged_in_user(user_list):       # step 2: this asks for user_list
    user_list.append("admin")        # "log in" = add admin to the list
    return "admin"


def test_logged_in_user_is_in_list(logged_in_user, user_list):
    # pytest ran user_list first, then logged_in_user.
    assert logged_in_user == "admin"
    assert "admin" in user_list


# --- autouse=True : runs for EVERY test in this file, without being asked ---
# Use it rarely. Good for "reset something before each test".
@pytest.fixture(autouse=True)
def runs_before_every_test():
    # print("this runs before every test")   <- uncomment and use -s to see it
    yield


def test_autouse_fixture_still_ran():
    # No fixture name in the parameters, but autouse ran it anyway.
    assert 1 + 1 == 2


# SUMMARY SECTION 7
#   A fixture can take another fixture as a parameter.
#   autouse=True = runs for all tests without asking.


# =====================================================================
# SECTION 8: PARAMETRIZE  (one test, many inputs)
# =====================================================================
# WHAT: run the SAME test many times with different data.
# WHY : instead of 5 nearly identical tests, write 1 test and a table.
#       (Java equivalent: TestNG @DataProvider)
# HOW : @pytest.mark.parametrize("names", [row1, row2, ...])
#         "names"  = ONE string with the parameter names, comma-separated
#         each row = a tuple, values in the SAME order as the names
#         the test function has parameters with EXACTLY those names
# Each row is its own test in the report. One failing row does not stop the rest.

# --- THE LONG WAY (what we want to avoid) ---
def test_grade_long_way_a():
    assert get_grade(95) == "A"


def test_grade_long_way_b():
    assert get_grade(80) == "B"


# --- THE PARAMETRIZE WAY: one test, four rows ---
@pytest.mark.parametrize(
    "marks, expected_grade",          # two parameter names
    [
        (95, "A"),                    # row 1: marks=95, expected_grade="A"
        (80, "B"),                    # row 2
        (60, "C"),                    # row 3
        (20, "F"),                    # row 4
    ],
)
def test_grade(marks, expected_grade):
    assert get_grade(marks) == expected_grade


# BOUNDARIES: test the EDGES of each range. Bugs love edges.
@pytest.mark.parametrize(
    "marks, expected_grade",
    [
        (90, "A"), (89, "B"),         # edge between A and B
        (75, "B"), (74, "C"),         # edge between B and C
        (50, "C"), (49, "F"),         # edge between C and F
        (0, "F"), (100, "A"),         # the minimum and maximum
    ],
)
def test_grade_boundaries(marks, expected_grade):
    assert get_grade(marks) == expected_grade


# ERROR cases: only bad inputs, one parameter
@pytest.mark.parametrize("bad_marks", [-1, 101, 1000])
def test_grade_rejects_bad_marks(bad_marks):
    with pytest.raises(ValueError):
        get_grade(bad_marks)


# ids= gives each row a readable name in the report.
# Without ids you see  test_grade_with_ids[95-A]. With ids you see  [top-student].
@pytest.mark.parametrize(
    "marks, expected_grade",
    [(95, "A"), (20, "F")],
    ids=["top-student", "failing-student"],
)
def test_grade_with_readable_ids(marks, expected_grade):
    assert get_grade(marks) == expected_grade


# pytest.param = give ONE row its own extra settings (id, marker...).
@pytest.mark.parametrize(
    "number, expected",
    [
        (2, True),
        (3, False),
        pytest.param(0, True, id="zero-is-even"),
        pytest.param(-4, True, marks=pytest.mark.smoke),   # only this row is "smoke"
    ],
)
def test_is_even_with_pytest_param(number, expected):
    assert is_even(number) is expected


# TWO @parametrize lines = ALL combinations (2 x 2 = 4 test runs).
@pytest.mark.parametrize("x", [1, 2])
@pytest.mark.parametrize("y", [10, 20])
def test_all_combinations(x, y):
    assert add(x, y) > 0            # runs for (1,10) (1,20) (2,10) (2,20)


# SUMMARY SECTION 8
#   @pytest.mark.parametrize("a, b", [(1, 2), (3, 4)])
#   names must match the function parameters. Each row = one test.


# =====================================================================
# SECTION 9: PARAMETRIZED FIXTURE  (the fixture runs once per value)
# =====================================================================
# WHAT: a FIXTURE that comes in several versions. Every test that uses
#       it runs once for EACH version.
# WHY : "run the same login test in Chrome AND Firefox" without copy-paste.
# HOW : @pytest.fixture(params=[value1, value2, ...])
#       the fixture must have a parameter called  request
#       inside the fixture:  request.param  = the CURRENT value
#
# Words to know:
#   params  = the list of values, written on the @pytest.fixture line
#   request = a special object pytest gives every fixture; its .param
#             is the value for this run
#
# NAME WARNING: do not name fixtures  page, browser, context  etc.
# Those are names used by the Playwright plugin. Clashes = confusing errors.

@pytest.fixture(params=["chrome", "firefox", "webkit"])
def my_browser(request):
    # pytest calls this 3 times: request.param is "chrome", then "firefox", then "webkit"
    return request.param


def test_browser_name_is_supported(my_browser):
    # This test runs 3 times, once per browser name.
    assert my_browser in ["chrome", "firefox", "webkit"]


# A parametrized fixture can return something bigger than one word.
# Here each value is a pair (tuple), so we unpack it into two names.
@pytest.fixture(params=[("chrome", 1280), ("firefox", 1024)])
def screen(request):
    browser_name, width = request.param      # unpack the pair
    return {"browser": browser_name, "width": width}


def test_screen_width_is_big_enough(screen):
    # Runs 2 times, once for each pair.
    assert screen["width"] >= 1024


# ids= for a parametrized fixture: readable names in the report.
@pytest.fixture(params=[1, 2], ids=["first-run", "second-run"])
def run_number(request):
    return request.param


def test_run_number_is_positive(run_number):
    assert run_number > 0


# SUMMARY SECTION 9
#   @pytest.fixture(params=[...]) + request.param inside the fixture.
#   Every test that asks for the fixture runs once per value.


# =====================================================================
# SECTION 10: INDIRECT PARAMETRIZE  (send values THROUGH a fixture)
# =====================================================================
# WHAT: normally the parametrize values go straight into the test.
#       With  indirect=True  they go into a FIXTURE first, and the fixture
#       decides what the test receives.
# WHY : when each value needs some setup (for example, creating an account).
# RULE: the parameter name in parametrize must match a fixture name.

@pytest.fixture
def wallet(request):
    # request.param = the value from parametrize (100, 0, or 999)
    starting_money = request.param
    return {"money": starting_money}          # the fixture builds the wallet


@pytest.mark.parametrize("wallet", [100, 0, 999], indirect=True)
def test_wallet_money_is_not_negative(wallet):
    # Runs 3 times: wallet is {"money": 100}, then {"money": 0}, then {"money": 999}
    assert wallet["money"] >= 0


# SUMMARY SECTION 10
#   parametrize + indirect=True  ->  value goes to the FIXTURE (via request.param).


# =====================================================================
# SECTION 11: MARKERS  (labels you put on tests)
# =====================================================================
# WHAT: a marker is a label written above a test:  @pytest.mark.<name>
# WHY : (1) run only some tests:   pytest -m smoke
#       (2) change how a test runs: skip it, or expect it to fail
#
# Built-in markers you should know:
#   skip(reason)        never run this test
#   skipif(cond, ...)   skip only when the condition is True
#   xfail(reason)       "I KNOW this fails (a bug)". Reported as XFAIL, not red.
#   parametrize(...)    seen above
#
# Your OWN labels (smoke, regression) work too. pytest warns that they are
# "unknown" unless you register them in a pytest.ini file. The warning is
# harmless. Example pytest.ini:
#       [pytest]
#       markers =
#           smoke: quick sanity tests
#           regression: full regression tests

@pytest.mark.smoke                  # run with:  pytest -m smoke
def test_smoke_add():
    assert add(1, 1) == 2


@pytest.mark.regression
def test_regression_multiply():
    assert multiply(0, 5) == 0


@pytest.mark.smoke                  # one test can have several labels
@pytest.mark.regression
def test_both_labels():
    assert multiply(-1, 5) == -5


@pytest.mark.skip(reason="Feature not built yet")
def test_skip_example():
    assert False                    # never runs, so it can never fail


@pytest.mark.skipif(sys.platform == "win32", reason="Only runs on Linux or Mac")
def test_skipif_example():
    assert os.sep == "/"            # skipped on Windows (sep is backslash there)


@pytest.mark.xfail(reason="Known bug: add() should not accept text")
def test_xfail_example():
    # This FAILS on purpose. pytest shows XFAIL (expected failure) instead of red.
    assert add("a", 1) == "a1"      # "a" + 1 raises TypeError


@pytest.mark.xfail(strict=True, reason="strict: if it passes, that is an error")
def test_xfail_strict_example():
    assert 1 == 2


def test_skip_from_inside_the_test():
    # Use pytest.skip when you only know the answer while the test is running.
    if sys.version_info < (3, 0):
        pytest.skip("needs Python 3")
    assert True


# SUMMARY SECTION 11
#   smoke/regression = your labels (pytest -m smoke).
#   skip = never run.  skipif = run only if condition is False.  xfail = expected fail.


# =====================================================================
# SECTION 12: BUILT-IN FIXTURES  (pytest gives these for free)
# =====================================================================
# WHAT: ready-made fixtures. You do NOT write them. Just use the name.
# HOW : write the name as a test parameter (same trick as Section 4).
# LIST ALL: pytest --fixtures

# tmp_path: a temporary folder that pytest deletes later.
# Use it when your code reads or writes files.
def test_tmp_path_writes_a_file(tmp_path):
    note = tmp_path / "notes.txt"            # "/" joins folder + file name
    note.write_text("hello pytest")
    assert note.read_text() == "hello pytest"


# capsys: catches everything the code PRINTS, so we can check it.
def test_capsys_checks_printed_text(capsys):
    print("Hello Rae")
    output = capsys.readouterr().out         # .out = what was printed
    assert output == "Hello Rae\n"           # print adds a new line at the end


# monkeypatch: CHANGE something just for this test. It is put back afterwards.
def test_monkeypatch_sets_environment_variable(monkeypatch):
    monkeypatch.setenv("APP_ENV", "staging")
    assert os.environ["APP_ENV"] == "staging"


def test_monkeypatch_replaces_a_function(monkeypatch):
    monkeypatch.setattr(os, "getcwd", lambda: "/fake/path")   # lambda = tiny function
    assert os.getcwd() == "/fake/path"


# caplog: catches LOG messages (written with the logging module).
def do_some_work():
    logging.getLogger("app").warning("disk almost full")


def test_caplog_catches_warning(caplog):
    with caplog.at_level(logging.WARNING):
        do_some_work()
    assert "disk almost full" in caplog.text


# SUMMARY SECTION 12
#   tmp_path = temp folder.  capsys = read prints.
#   monkeypatch = temporary change.  caplog = read log messages.


# =====================================================================
# SECTION 13: MOCKING  (use a FAKE instead of the real thing)
# =====================================================================
# WHAT: a MOCK is a fake object. We decide what it answers, and it
#       REMEMBERS how it was used.
# WHY : real tests must not call a real payment site or real email server.
#       It is slow, can fail, and can change real data.
#
# Main words:
#   Mock()                       creates the fake
#   fake.method.return_value = x answer x when method() is called
#   fake.method.side_effect = E  throw error E when method() is called
#   fake.method.assert_called_once_with(...)  check how it was used
#   patch("module.name")         temporarily replace a real thing by name

def test_get_user_name_with_fake_api():
    fake_api = Mock()                                       # the fake
    fake_api.get.return_value = {"status": 200, "name": "Rae"}

    assert get_user_name(fake_api, 1) == "Rae"
    fake_api.get.assert_called_once_with("/users/1")        # was it called correctly?


def test_get_user_name_when_not_found():
    fake_api = Mock()
    fake_api.get.return_value = {"status": 404}
    assert get_user_name(fake_api, 999) is None


def test_get_user_name_when_server_is_down():
    fake_api = Mock()
    fake_api.get.side_effect = ConnectionError("server down")   # fake an error
    with pytest.raises(ConnectionError):
        get_user_name(fake_api, 1)


def test_patch_temporarily_replaces_getcwd():
    # Inside the "with" block, os.getcwd is replaced. After it, it is normal again.
    with patch("os.getcwd", return_value="/pretend/folder"):
        assert os.getcwd() == "/pretend/folder"
    assert os.getcwd() != "/pretend/folder"


# SUMMARY SECTION 13
#   Mock = fake that remembers calls.  return_value = answer.
#   side_effect = error.  patch = temporary replacement.


# =====================================================================
# SECTION 14: WARNINGS  (pytest.warns)
# =====================================================================
# A warning is a message like "this function is old, do not use it".
# pytest.warns checks that the warning really happens.

def old_function():
    warnings.warn("old_function is deprecated", DeprecationWarning)
    return 1


def test_old_function_gives_warning():
    with pytest.warns(DeprecationWarning):
        old_function()


# =====================================================================
# SECTION 15: PRACTICE TASKS  (typical interview questions)
# =====================================================================
# Method to use in an interview:
#   1. say what the function should do
#   2. list cases: normal, boundaries, invalid input, errors
#   3. write them with parametrize, use a fixture for shared setup

# --- Task 1: password rules ---
@pytest.mark.parametrize(
    "password, expected",
    [
        ("Passw0rdOK", True),          # happy path
        ("Short1A", False),            # too short (7 characters)
        ("Exactly8", True),            # exactly 8 characters: boundary, valid
        ("NoDigitsHere", False),       # no digit
        ("alllowercase1", False),      # no uppercase
        ("ALLUPPERCASE", False),       # no digit
        ("", False),                   # empty
        (None, False),                 # wrong type
        (12345678, False),             # wrong type (a number)
    ],
)
def test_password_rules(password, expected):
    assert is_valid_password(password) is expected


# --- Task 2: a stack with a fixture ---
@pytest.fixture
def stack():
    return []                          # an empty stack


def test_stack_starts_empty(stack):
    assert len(stack) == 0


def test_stack_pop_returns_last_pushed(stack):
    push(stack, 1)
    push(stack, 2)
    assert pop(stack) == 2             # last in, first out
    assert pop(stack) == 1


def test_stack_pop_empty_raises_error(stack):
    with pytest.raises(IndexError):
        pop(stack)


# --- Task 3: fake API response (works offline) ---
@pytest.fixture
def fake_response():
    return {"status_code": 200, "body": {"id": 1, "name": "Rae", "email": "rae@example.com"}}


def test_response_status_is_200(fake_response):
    assert fake_response["status_code"] == 200


def test_response_body_has_fields(fake_response):
    body = fake_response["body"]
    for key in ("id", "name", "email"):        # every required field exists
        assert key in body
    assert isinstance(body["id"], int)         # type check
    assert "@" in body["email"]                # simple email check


# --- Task 4: a fixture that creates AND cleans up data ---
@pytest.fixture
def temp_user(database):
    user = {"name": "tester", "id": 99}
    database["users"].append(user)             # setup: create the user
    yield user                                 # the test runs here
    database["users"].remove(user)             # cleanup: delete the user


def test_temp_user_is_in_database(temp_user, database):
    assert temp_user in database["users"]


# --- Task 5: warm-up questions ---
@pytest.mark.parametrize(
    "text, expected",
    [
        ("madam", True),
        ("Race car", True),                    # spaces and capitals ignored
        ("A man, a plan, a canal: Panama", True),
        ("hello", False),
        ("", True),
    ],
)
def test_palindrome(text, expected):
    assert is_palindrome(text) is expected


@pytest.mark.parametrize("number, expected", [(3, "Fizz"), (5, "Buzz"), (15, "FizzBuzz"), (7, "7")])
def test_fizzbuzz_answers(number, expected):
    assert fizzbuzz(number) == expected


# --- Task 6: read test data from a file ---
def test_data_from_json_file(tmp_path):
    data_file = tmp_path / "cases.json"
    data_file.write_text(json.dumps([          # Python list -> JSON text
        {"a": 1, "b": 2, "expected": 3},
        {"a": 10, "b": -5, "expected": 5},
    ]))
    cases = json.loads(data_file.read_text())  # JSON text -> Python list
    for case in cases:
        assert add(case["a"], case["b"]) == case["expected"]


# =====================================================================
# SECTION 16: INTERVIEW THEORY  (answer out loud)
# =====================================================================
# Q1. What is pytest?            A Python test framework: plain assert, fixtures,
#                                parametrize, markers, many plugins.
# Q2. How are tests found?       Files test_*.py, functions test_*.
# Q3. What is a fixture?         Reusable setup (and cleanup with yield),
#                                given to tests by parameter name.
# Q4. Fixture scopes?            function (default), class, module, package, session.
# Q5. What is conftest.py?       Shared fixtures file. pytest loads it automatically.
# Q6. Same test, many inputs?    @pytest.mark.parametrize.
# Q7. Parametrized fixture?      @pytest.fixture(params=[...]) + request.param.
# Q8. skip vs skipif vs xfail?   skip: never run. skipif: run when a condition is False.
#                                xfail: run, but a failure is expected (known bug).
# Q9. Check an error?            with pytest.raises(ValueError, match="text"):
# Q10. Run only some tests?      -k "name",  -m marker,  --lf (last failed).
# Q11. Run in parallel?          pytest-xdist:  pytest -n 4
# Q12. Flaky tests?              Find the root cause first. --reruns is a temporary fix. 
# Q13. monkeypatch vs Mock?      monkeypatch swaps and restores. Mock also records calls.
# Q14. Why not collected?        wrong file name, wrong function name, or an import error.
# Q15. Playwright and pytest?    pytest-playwright gives a "page" fixture. Same ideas.
#
# COMMON MISTAKES THAT COST MARKS
#   - file named pytest.py, or function check_x (not collected)
#   - no boundary or invalid inputs
#   - tests that depend on each other's order
#   - comparing decimals with ==   (use pytest.approx)
#   - "assert x == True"           (write  assert x)


# =====================================================================
# RUN THIS FILE DIRECTLY (optional)
# =====================================================================
if __name__ == "__main__":
    import sys as _sys
    _sys.exit(pytest.main([__file__, "-v", "-s"]))