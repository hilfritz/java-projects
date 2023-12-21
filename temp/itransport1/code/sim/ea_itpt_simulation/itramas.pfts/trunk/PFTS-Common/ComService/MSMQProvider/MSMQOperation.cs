using System;
using System.Collections.Generic;
using System.Text;
using System.Messaging;
using Steria.Itramas.Pfts.EntLog;
using System.Threading;

namespace Steria.Itramas.Pfts.MSMQProvider.Operation
{
    /// <summary>
    /// 
    /// </summary>
    /// <typeparam name="T"></typeparam>
    /// <remarks></remarks>
    public class MSMQOperation<T>
    {
        /// <summary>
        /// 
        /// </summary>
        private System.Messaging.MessageQueue myQueue = null;
        /// <summary>
        /// 
        /// </summary>
        private string _queuePath;

        /// <summary>
        /// Initializes a new instance of the <see cref="MSMQOperation&lt;T&gt;"/> class.
        /// </summary>
        /// <param name="queuePath">The queue path.</param>
        /// <remarks></remarks>
        public MSMQOperation(string queuePath)
        {
            try
            {
                if (MessageQueue.Exists(queuePath))
                    //creates an instance MessageQueue, which points to the already existing MyQueue
                    myQueue = new System.Messaging.MessageQueue(queuePath);
                else
                    //creates a new transactional queue called MyQueue    
                    myQueue = MessageQueue.Create(queuePath, true);

                this._queuePath = queuePath;
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQOperation<T>).ToString(), "ERROR",
                    System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());
            }
        }

        /// <summary>
        /// Sends the MSG to MSMQ.
        /// </summary>
        /// <param name="obj">The obj.</param>
        /// <param name="queuePath">The queue path.</param>
        /// <param name="queueLabel">The queue label.</param>
        /// <remarks></remarks>
        public void SendMsgToMSMQ(T obj, string queuePath, string queueLabel)
        {
            //Thread.Sleep(10); //give a little delay timing to send.
            try
            {
                using (MessageQueueTransaction txn = new MessageQueueTransaction())
                {
                    //if (txn.Status == MessageQueueTransactionStatus.Initialized)
                    //{
                        txn.Begin();
                        // Create a message containing an object.
                        System.Messaging.Message myMessage = new System.Messaging.Message(obj, new BinaryMessageFormatter());

                        myMessage.Label = queueLabel;
                        myMessage.AppSpecific = 1;
                        myMessage.Priority = MessagePriority.Normal;
                        myQueue.Send(myMessage, txn);
                        txn.Commit();
                    //}
                }
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQOperation<T>).ToString(), "ERROR",
                System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());
            }
        }

        /// <summary>
        /// Sends the MSG to MSMQ.
        /// </summary>
        /// <param name="obj">The obj.</param>
        /// <param name="queuePath">The queue path.</param>
        /// <param name="queueLabel">The queue label.</param>
        /// <param name="msgPriority">The MSG priority.</param>
        /// <remarks></remarks>
        public void SendMsgToMSMQ(T obj, string queuePath, string queueLabel, MessagePriority msgPriority)
        {
            try
            {
                using (MessageQueueTransaction txn = new MessageQueueTransaction())
                {
                    txn.Begin();
                    // Create a message containing an object.
                    System.Messaging.Message myMessage = new System.Messaging.Message(obj, new BinaryMessageFormatter());

                    myMessage.Label = queueLabel;
                    myMessage.AppSpecific = 1;
                    myMessage.Priority = msgPriority;
                    myQueue.Send(myMessage, txn);
                    txn.Commit();
                }

            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQOperation<T>).ToString(), "ERROR",
                System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());
            }
        }

        /// <summary>
        /// Deletes all queues.
        /// </summary>
        /// <remarks></remarks>
        public void DeleteAllQueues()
        {
            //declare array of Messages
            System.Messaging.MessageQueue[] arQueues;
            try
            {
                //List the private queues on the machine
                arQueues = MessageQueue.GetPublicQueuesByMachine(System.Net.Dns.GetHostName());
                foreach (MessageQueue oQueue in arQueues)
                {
                    MessageQueue.Delete(@".\" + oQueue.QueueName);
                    Console.WriteLine("\nDeleted: " + oQueue.QueueName);
                }
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQOperation<T>).ToString(), "ERROR",
                    System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());
            }
        }

        /// <summary>
        /// Deletes the queue.
        /// </summary>
        /// <param name="queuePath">The queue path.</param>
        /// <remarks></remarks>
        public void DeleteQueue(string queuePath)
        {
            try
            {
                System.Messaging.MessageQueue.Delete(queuePath);
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQOperation<T>).ToString(), "ERROR",
                    System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());
            }
        }

        /// <summary>
        /// Purges the message.
        /// </summary>
        /// <remarks></remarks>
        public void PurgeMessage()
        {
            try
            {
                if (MessageQueue.Exists(this._queuePath))
                    myQueue.Purge();
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQOperation<T>).ToString(), "ERROR",
                    System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());

            }
        }
    }
}
