using System;
using System.Collections.Generic;
using System.Text;
using System.Threading;
using System.Messaging;
using System.Runtime.Serialization;
using Steria.Itramas.Pfts.EntLog;

namespace Steria.Itramas.Pfts.MSMQProvider.Listener
{
    /// <summary>
    /// Following the Observer Pattern, this class listens for messages in MSMQ and
    /// notifies a subscriber callback method.
    /// </summary>
    /// <remarks></remarks>
    public class MSMQListener
    {
        /// <summary>
        /// Holds the message queue to listen to.
        /// </summary>
        private System.Messaging.MessageQueue m_objMsmq2Listen;
        /// <summary>
        /// Holds the subscriber callback method.
        /// </summary>
        private WaitCallback m_objSubscriberMethod;
        /// <summary>
        /// Indicates if observer is running.
        /// </summary>
        private bool m_blnRunning = false;

        /// <summary>
        /// Start listening for messages.
        /// </summary>
        /// <remarks></remarks>
        private void Observe()
        {
            // start listening for messages
            try
            {
                m_objMsmq2Listen.BeginReceive();
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQListener).ToString(), "ERROR",
                    System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());

            }
        }

        /// <summary>
        /// Implements the System.Messaging.ReceiveCompletedEventHandler.
        /// When message is enqueued, this method will dequeue it.
        /// </summary>
        /// <param name="sender">The sender.</param>
        /// <param name="objArgs">The <see cref="System.Messaging.ReceiveCompletedEventArgs"/> instance containing the event data.</param>
        /// <remarks></remarks>
        private void OnMessageReceived(object sender, System.Messaging.ReceiveCompletedEventArgs objArgs)
        {
            try
            {
                System.Messaging.Message objRawMsg = m_objMsmq2Listen.EndReceive(objArgs.AsyncResult);

                // do not block out listening thread, use ThreadPool to process the message
                //ThreadPool.QueueUserWorkItem(m_objSubscriberMethod, objRawMsg);

                m_objSubscriberMethod.Invoke(objRawMsg);

                // continue listening for messages
                objRawMsg.Dispose();
                objRawMsg = null;
                m_objMsmq2Listen.BeginReceive();
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQListener).ToString(), "ERROR",
                    System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());
            }
        }

        /// <summary>
        /// Constructor.
        /// </summary>
        /// <param name="objMQ">The obj MQ.</param>
        /// <param name="objSubscriberMethod">The obj subscriber method.</param>
        /// <remarks></remarks>
        public MSMQListener(System.Messaging.MessageQueue objMQ, WaitCallback objSubscriberMethod)
        {
            try
            {
                m_objMsmq2Listen = objMQ;
                //m_objMsmq2Listen.Formatter = new XmlMessageFormatter();
                m_objMsmq2Listen.Formatter = new BinaryMessageFormatter();

                // Add an event handler for the ReceiveCompleted event.
                objMQ.ReceiveCompleted += new
                    System.Messaging.ReceiveCompletedEventHandler(OnMessageReceived);

                m_objSubscriberMethod = objSubscriberMethod;
            }
            catch (Exception ex)
            {
                //write errors to the log file
                EntLog.LogManager.WriteLog(typeof(MSMQListener).ToString(), "ERROR",
                    System.Reflection.MethodBase.GetCurrentMethod().Name.ToString(), ex.Message.ToString() + "\t" + ex.StackTrace.ToString());
            }
        }

        /// <summary>
        /// Start this observer.
        /// </summary>
        /// <remarks></remarks>
        public void Begin()
        {
            if (!m_blnRunning)
            {
                m_blnRunning = true;

                Observe();
            }
        }

        /// <summary>
        /// Stop this observer.
        /// </summary>
        /// <remarks></remarks>
        public void Terminate()
        {
            if (m_blnRunning)
            {
                m_blnRunning = false;
            }
        }
    }
}
