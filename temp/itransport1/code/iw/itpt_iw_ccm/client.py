import socket
import select
import msvcrt
from time import gmtime, strftime, sleep

HEADER_SIZE = 27

def kbfunc():
    return ord(msvcrt.getch()) if msvcrt.kbhit() else 0

def prepareStr(input, cmdType):
	curr_time = strftime("%d%m%y%H%M%S", gmtime())
	result = ":".join(["\2IR", curr_time, str(len(input)+HEADER_SIZE).zfill(4), cmdType])
	result = "".join([result, "|", input, "\r"])
	return result

client = socket.socket (socket.AF_INET, socket.SOCK_STREAM)
print "Waiting for server to be available..."

while True:
	try:
		client.connect(('localhost', 5555));
		break
	except:
		sleep(2.0)
print "Server connected"
print client.recv(1024)

ewayMap = { "c":"ECR", "s":"ESP", "e":"EEP", "g":"ECP" }
eaMap = { "c":"CCR", "s":"CSP", "e":"CEP", "g":"CCP" }
juncMap = { "c":"JCR", "s":"JSP", "e":"JEP", "g":"CCE" }
promptMap = { "c":"Create New IR: ", "s":"Set IR start point: ", "e":"Set IR end point: ", "g":"Set IR congestion end point: " }
cmdMap = eaMap

try:
	while True:
		input = raw_input("Enter: ")
		if input == "q" or input == "Q":
			break
		if input == "h" or input == "H":
			print "Switching mode commands:"
			print "j = Switch to Junction mode\nw = Switch to Eway mode\na = Switch to EA mode\n"
			print "IR commands"
			print "c = Create new IR\ns = Set IR start point\ne = Set IR end point\ng = Set IR congestion end point"
			
		elif input == "r" or input == "R":
			try:
				client.settimeout(1.0)
				print client.recv(1024)
				client.settimeout(None)
			except:
				print "Time out"
		elif input == "w" or input == "W":
			cmdMap = ewayMap
			print "Switched to Eway mode"
		elif input == "a" or input == "A":
			cmdMap = eaMap
			print "Switched to EA mode"
		elif input == "j" or input == "J":
			cmdMap = juncMap
			print "Switched to Junction mode"
		else:
			input2 = raw_input(promptMap[input])
			print prepareStr(input2, cmdMap[input])
			client.send(prepareStr(input2, cmdMap[input]))
			try:
				client.settimeout(2.0)
				print client.recv(1024)
				client.settimeout(None)
			except:
				pass
		print
finally:
	client.close()

