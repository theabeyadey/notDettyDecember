def capitalizer(sentence):
    upper_case_sentence = ""

    for character in sentence:
        if 'a' <= character <= 'z':
            
            to_upper_case = chr(ord(character) - 32)
            upper_case_sentence += to_upper_case
        else:
            upper_case_sentence += character

    return upper_case_sentence

capitalized_result = capitalizer("The lord is good")
print(capitalized_result)

